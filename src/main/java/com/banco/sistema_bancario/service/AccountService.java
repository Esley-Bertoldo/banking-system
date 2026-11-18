
package com.banco.sistema_bancario.service;

import com.banco.sistema_bancario.dto.account.AccountResponseDTO;
import com.banco.sistema_bancario.dto.transfer.TransferStatementDTO;
import com.banco.sistema_bancario.entities.Account;
import com.banco.sistema_bancario.entities.Transfer;
import com.banco.sistema_bancario.repository.AccountRepository;
import com.banco.sistema_bancario.repository.TransferRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    private final TransferRepository transferRepository;

    public AccountService(AccountRepository accountRepository, TransferRepository transferRepository) {
        this.accountRepository = accountRepository;
        this.transferRepository = transferRepository;
    }

    public AccountResponseDTO findByClientCpf(String cpf) {

        Account account = accountRepository.findByClient_Cpf(cpf)
                .orElseThrow();

        return new AccountResponseDTO(
                account.getId(),
                account.getAccountNumber(),
                account.getAgency(),
                account.getBalance(),
                account.getStatus(),
                account.getOpeningDate()
        );
    }


    public List<TransferStatementDTO> getStatement(String cpf) {

        Account account = accountRepository.findByClient_Cpf(cpf)
                .orElseThrow();

        List<Transfer> transfers =
                transferRepository
                        .findByOriginAccount_IdOrDestinationAccount_IdOrderByTransferDateDesc(
                                account.getId(),
                                account.getId()
                        );

        return transfers.stream()
                .map(transfer -> {

                    boolean sent = transfer.getOriginAccount()
                            .getId()
                            .equals(account.getId());

                    String type = sent ? "SENT" : "RECEIVED";

                    String otherClientName = sent ? transfer.getDestinationAccount().getClient().getName() : transfer.getOriginAccount().getClient().getName();

                    return new TransferStatementDTO(
                            transfer.getId(),
                            type,
                            transfer.getAmount(),
                            transfer.getDescription(),
                            transfer.getTransferDate(),
                            otherClientName
                    );
                }).toList();
    }

}
