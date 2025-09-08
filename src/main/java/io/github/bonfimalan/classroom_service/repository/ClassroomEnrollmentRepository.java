package io.github.bonfimalan.classroom_service.repository;

import io.github.bonfimalan.classroom_service.domain.ClassEnrollment;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface ClassroomEnrollmentRepository extends CrudRepository<ClassEnrollment, UUID> {
}
