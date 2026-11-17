package com.banco.sistema_bancario.service;

import com.banco.sistema_bancario.dto.user.UserLoginDTO;
import com.banco.sistema_bancario.dto.user.UserResponseDTO;
import com.banco.sistema_bancario.entities.Account;
import com.banco.sistema_bancario.entities.Client;
import com.banco.sistema_bancario.entities.User;
import com.banco.sistema_bancario.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public UserResponseDTO login(UserLoginDTO dto) {

        User user = userRepository.findByClient_Cpf(dto.getCpf()).orElseThrow();

        if (!user.getPassword().equals(dto.getPassword())) {
            throw new RuntimeException();
        }

        Client client = user.getClient();
        Account account = client.getAccount();

        return new UserResponseDTO(
                client.getId(),
                client.getName(),
                client.getMotherName(),
                client.getEmail(),
                client.getCpf(),
                account.getAccountNumber(),
                account.getAgency(),
                account.getBalance(),
                account.getStatus()
        );
    }
}