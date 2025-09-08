package io.github.bonfimalan.classroom_service.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.Set;

@Entity
public class User extends BaseEntity {
    private String firstName;
    private String lastName;
    private String email;

    @OneToMany(mappedBy = "user")
    Set<ClassEnrollment> classEnrollments;
}
