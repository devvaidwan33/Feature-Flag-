package com.example.demo.Repository;

import com.example.demo.Model.Organisation;
import com.example.demo.Model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProjectRepository extends JpaRepository<Project,UUID> {

    List<Project> findByOrganisationId(UUID organisationId);

}

