package com.task.lms.repository;

import com.task.lms.model.entity.CourseAssignment;
import com.task.lms.model.entity.Courses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ICoursesAssignmentRepository extends JpaRepository<CourseAssignment, UUID> {

    @Query("SELECT ca.course FROM CourseAssignment ca WHERE ca.classroom.id = :classroomId")
    List<Courses> findCoursesByClassroomId(@Param("classroomId") UUID classroomId);
}
