package io.github.bonfimalan.classroom_service.repository;

import io.github.bonfimalan.classroom_service.domain.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ClassroomRepository extends JpaRepository<Classroom, UUID> {
}
