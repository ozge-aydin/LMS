package com.task.lms.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.task.lms.model.entity.base.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name="users")
@AllArgsConstructor
@NoArgsConstructor
@Data
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Users implements Serializable {

    @Id
    @GeneratedValue
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "first_name", length = 50)
    private String firstName;

    @Column(name = "last_name", length = 50)
    private String lastName;

    @Column(length = 254, unique = true)
    private String email;

    @JsonIgnore
    @Size(min = 1, max = 64)
    @Column(length = 64)
    private String password;

    @JoinColumn(name = "profile_id", referencedColumnName = "ID")
    @ManyToOne(fetch = FetchType.EAGER)
    private ProfileTypes profile;

    @JoinColumn(name = "organization_id", referencedColumnName = "ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Organizations organization;

    @JoinColumn(name = "classroom_id", referencedColumnName = "ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private Classrooms classroom;

    @JsonIgnore
    @OneToMany(mappedBy = "teacher")
    private List<TeacherClassroomAssignment> teacherAssignments;

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", profile=" + profile +
                ", organization=" + organization +
                ", classroom=" + classroom +
                ", teacherAssignments=" + teacherAssignments +
                '}';
    }
}
