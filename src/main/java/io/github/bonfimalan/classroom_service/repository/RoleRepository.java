package io.github.bonfimalan.classroom_service.repository;

import io.github.bonfimalan.classroom_service.domain.Role;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface RoleRepository extends CrudRepository<Role, UUID> {
}
