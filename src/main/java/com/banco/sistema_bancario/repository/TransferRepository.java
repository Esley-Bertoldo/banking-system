package com.banco.sistema_bancario.repository;

import com.banco.sistema_bancario.entities.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository extends JpaRepository<Transfer,Long> {
}
