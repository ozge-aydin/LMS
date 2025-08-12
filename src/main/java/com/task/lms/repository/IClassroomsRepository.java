package com.task.lms.repository;

import com.task.lms.model.entity.Classrooms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface IClassroomsRepository extends JpaRepository<Classrooms, UUID> {

    boolean existsByOrganizationId(UUID organizationId);

}
