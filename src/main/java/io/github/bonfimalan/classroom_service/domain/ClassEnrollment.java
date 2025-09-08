package io.github.bonfimalan.classroom_service.domain;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
public class ClassEnrollment {
    @EmbeddedId
    private ClassEnrollmentKey id;

    @ManyToOne
    @MapsId("classroomId")
    private Classroom classroom;

    @ManyToOne
    @MapsId("userId")
    private User user;

    @Column(nullable = false)
    private ClassroomEnrollmentType enrollmentType;

    private OffsetDateTime enrollmentDate;
    private boolean deleted;
}
