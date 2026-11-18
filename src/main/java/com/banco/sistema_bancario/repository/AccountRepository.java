package com.banco.sistema_bancario.repository;

import com.banco.sistema_bancario.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account,Long> {

    Optional<Account> findByClient_Cpf(String cpf);
}
