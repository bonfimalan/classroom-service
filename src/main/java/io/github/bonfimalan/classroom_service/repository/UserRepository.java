package io.github.bonfimalan.classroom_service.repository;

import io.github.bonfimalan.classroom_service.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
}
