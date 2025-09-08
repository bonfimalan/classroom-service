package io.github.bonfimalan.classroom_service.domain;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@MappedSuperclass
public abstract class BaseEntity {
    @Id
    @UuidGenerator
    private UUID id;

    private OffsetDateTime createdAt;
    private OffsetDateTime modifiedAt;
    private boolean deleted;
}
