package io.github.bonfimalan.classroom_service.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Role extends BaseEntity {
    @Column(nullable = false)
    private AccessLevel accessLevel;

    @OneToOne
    @JoinColumn(name = "classroom_id")
    private Classroom classroom;
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
