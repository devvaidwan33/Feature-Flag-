package com.example.demo.Service;

import com.example.demo.exception.NotFoundException;
import com.example.demo.Model.Environment;
import com.example.demo.Model.Organisation;
import com.example.demo.Model.Project;
import com.example.demo.Repository.EnvironmentRepository;
import com.example.demo.Repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
public class ProjectService {

    private static final List<String> DEFAULT_ENVIRONMENTS = List.of("dev", "staging", "prod");

    private final OrganisationService organisationService;
    private final ProjectRepository projectRepository;
    private final EnvironmentRepository environmentRepository;

    public ProjectService(OrganisationService organisationService,
                          ProjectRepository projectRepository,
                          EnvironmentRepository environmentRepository) {
        this.organisationService = organisationService;
        this.projectRepository = projectRepository;
        this.environmentRepository = environmentRepository;
    }

    public Project create(UUID organisationId, String name) {
        Organisation organisation = organisationService.getById(organisationId);  // 404 if it doesn't exist
        Project project = projectRepository.save(new Project(UUID.randomUUID(), organisation.getId(), name));

        for (String key : DEFAULT_ENVIRONMENTS) {
            environmentRepository.save(new Environment(UUID.randomUUID(), project.getOrganisationId(), project.getId(), key));
        }
        return project;
    }

    public Project getById(UUID id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Project " + id + " not found"));
    }

    public List<Project> getAllForOrganisation(UUID organisationId) {
        organisationService.getById(organisationId);  // 404 if it doesn't exist
        return projectRepository.findByOrganisationId(organisationId);
    }

    public List<Environment> getEnvironments(UUID projectId) {
        getById(projectId);  // 404 if it doesn't exist
        return environmentRepository.findByProjectId(projectId).stream()
                .sorted(Comparator.comparing(environment -> DEFAULT_ENVIRONMENTS.indexOf(environment.getKey())))
                .toList();
    }
}