package com.banco.sistema_bancario.controller;

import com.banco.sistema_bancario.service.TransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("transfers")
public class TransferController {

    @Autowired
    private TransferService transferService;
}
