package com.task.lms.repository;

import com.task.lms.model.entity.Courses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ICoursesRepository  extends JpaRepository<Courses, UUID> {
}
