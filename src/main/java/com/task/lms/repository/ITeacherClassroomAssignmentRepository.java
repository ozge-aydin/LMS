package com.task.lms.repository;

import com.task.lms.model.entity.Classrooms;
import com.task.lms.model.entity.Courses;
import com.task.lms.model.entity.TeacherClassroomAssignment;
import com.task.lms.model.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ITeacherClassroomAssignmentRepository extends JpaRepository<TeacherClassroomAssignment, UUID> {

    @Query("SELECT c FROM Classrooms c JOIN TeacherClassroomAssignment tca ON tca.classroom.id = c.id WHERE tca.teacher.id = :teacherId")
    List<Classrooms> findClassroomsByTeacherId(@Param("teacherId") UUID teacherId);


    @Query("""
        SELECT u FROM Users u WHERE u.classroom.id IN (
            SELECT tca.classroom.id FROM TeacherClassroomAssignment tca WHERE tca.teacher.id = :teacherId
        )
    """)
    List<Users> findStudentsByTeacherId(@Param("teacherId") UUID teacherId);

    @Query("""
        SELECT DISTINCT ca.course FROM CourseAssignment ca WHERE ca.classroom.id IN (
            SELECT tca.classroom.id FROM TeacherClassroomAssignment tca WHERE tca.teacher.id = :teacherId
        )
    """)
    List<Courses> findCoursesByTeacherId(@Param("teacherId") UUID teacherId);

}
