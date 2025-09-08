package io.github.bonfimalan.classroom_service.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.UUID;

@Embeddable
@EqualsAndHashCode
public class ClassEnrollmentKey implements Serializable {
    @Column(name = "classroom_id")
    private UUID classroomId;
    @Column(name = "user_id")
    private UUID userId;
}
