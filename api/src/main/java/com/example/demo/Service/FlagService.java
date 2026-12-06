package com.example.demo.Service;

import com.example.demo.Model.Environment;
import com.example.demo.Model.Flag;
import com.example.demo.Model.FlagEnvironmentState;
import com.example.demo.Model.Project;
import com.example.demo.Repository.FlagEnvironmentStateRepository;
import com.example.demo.Repository.FlagRepository;
import com.example.demo.dto.FlagResponse;
import com.example.demo.exception.ConflictException;
import com.example.demo.exception.NotFoundException;
//import org.hibernate.cfg.Environment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class FlagService {
    private final ProjectService projectService;
    private final FlagRepository flagRepository;
    private final FlagEnvironmentStateRepository flagEnvironmentStateRepository;

    public FlagService(ProjectService projectService, FlagRepository flagRepository, FlagEnvironmentStateRepository flagEnvironmentStateRepository) {
        this.projectService = projectService;
        this.flagRepository = flagRepository;
        this.flagEnvironmentStateRepository=flagEnvironmentStateRepository;
    }

    public FlagResponse  create(UUID projectId, String key, String name, String description) {
        Project project = projectService.getById(projectId);  // 404 if it doesn't exist

        if (flagRepository.existsByProjectIdAndKey(projectId, key)) {
            throw new ConflictException("A flag with key '" + key + "' already exists in this project");
        }

        Flag flag = new Flag(UUID.randomUUID(), project.getOrganisationId(), project.getId(), key, name, description);
        flagRepository.save(flag);

        for (Environment environment : projectService.getEnvironments(projectId)) {
            flagEnvironmentStateRepository.save(new FlagEnvironmentState(
                    UUID.randomUUID(), flag.getOrganizationId(), flag.getId(), environment.getId(), false));
        }
        return toResponse(flag);
    }

    public FlagResponse  create(UUID projectId, String key, String name) {

        return create(projectId, key, name, null);
    }

    public FlagResponse getById(UUID id) {
        return toResponse(findFlag(id));

    }

    public List<FlagResponse> getAllForProject(UUID projectId) {
        projectService.getById(projectId);  // 404 if it doesn't exist
        List<FlagResponse> responses = new ArrayList<>();
        for (Flag flag : flagRepository.findByProjectId(projectId)) {
            responses.add(toResponse(flag));
        }
        return responses;
    }

    public FlagResponse setEnabled(UUID flagId,UUID environmentId, boolean enabled) {
        Flag flag = findFlag(flagId);  // 404 if the flag doesn't exist
        FlagEnvironmentState state =  flagEnvironmentStateRepository.findByFlagIdAndEnvironmentId(flagId, environmentId)
                .orElseThrow(() -> new NotFoundException("Environment " + environmentId + " not found for flag " + flagId));

        state.setEnabled(enabled);
        flagEnvironmentStateRepository.save(state);
        return toResponse(flag);

    }
    private Flag findFlag(UUID id) {
        return flagRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Flag " + id + " not found"));
    }
    private FlagResponse toResponse(Flag flag) {
        List<FlagEnvironmentState> states = flagEnvironmentStateRepository.findByFlagId(flag.getId());
        List<FlagResponse.EnvironmentState> environments = new ArrayList<>();

        for (Environment environment : projectService.getEnvironments(flag.getProjectId())) {
            for (FlagEnvironmentState state : states) {
                if (state.getEnvironmentId().equals(environment.getId())) {
                    environments.add(new FlagResponse.EnvironmentState(environment.getId(), environment.getKey(), state.isEnabled()));
                }
            }
        }
        return new FlagResponse(flag.getId(), flag.getProjectId(), flag.getKey(), flag.getName(), environments);
    }

    public void deleteById(UUID id){
        flagRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Flag " + id + " not found"));
        flagRepository.deleteById(id);
    }
}
