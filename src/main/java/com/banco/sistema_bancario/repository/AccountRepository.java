package com.banco.sistema_bancario.repository;

import com.banco.sistema_bancario.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,Long> {
}
