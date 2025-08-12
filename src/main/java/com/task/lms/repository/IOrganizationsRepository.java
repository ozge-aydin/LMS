package com.task.lms.repository;

import com.task.lms.model.entity.Organizations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface IOrganizationsRepository extends JpaRepository<Organizations, UUID> {

    boolean existsByBrandId(UUID brandId);
}
