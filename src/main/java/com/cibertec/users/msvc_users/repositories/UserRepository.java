package com.cibertec.users.msvc_users.repositories;

// src/main/java/com/cibertec/users/repositories/UserRepository.java

import com.cibertec.users.msvc_users.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}