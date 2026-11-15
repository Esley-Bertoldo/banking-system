package com.banco.sistema_bancario.repository;

import com.banco.sistema_bancario.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
