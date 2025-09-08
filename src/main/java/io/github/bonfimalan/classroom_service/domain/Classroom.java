package io.github.bonfimalan.classroom_service.domain;

import jakarta.persistence.Entity;

@Entity
public class Classroom extends BaseEntity {
    private String name;
}
