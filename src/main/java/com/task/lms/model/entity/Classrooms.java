package com.task.lms.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.task.lms.model.entity.base.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;


@Entity
@Table(name="classrooms")
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Classrooms implements Serializable {

    @Id
    @GeneratedValue
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(length = 100)
    private String name;

    @JoinColumn(name = "organization_id", referencedColumnName = "ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Organizations organization;

    @JsonIgnore
    @OneToMany(mappedBy = "classroom", fetch = FetchType.LAZY)
    private List<Users> userList;

    @JsonIgnore
    @OneToMany(mappedBy = "classroom", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CourseAssignment> assignments;

    @JsonIgnore
    @OneToMany(mappedBy = "classroom")
    private List<TeacherClassroomAssignment> teacherAssignments;

}
