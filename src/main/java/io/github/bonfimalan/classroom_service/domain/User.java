package io.github.bonfimalan.classroom_service.domain;

import jakarta.persistence.Entity;

@Entity
public class User extends BaseEntity {
    private String firstName;
    private String lastName;
    private String email;
}
