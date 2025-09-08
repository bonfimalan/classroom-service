package io.github.bonfimalan.classroom_service.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.Set;

@Entity
public class Classroom extends BaseEntity {
    private String name;

    @OneToMany(mappedBy = "classroom")
    Set<ClassEnrollment> classEnrollments;
}
