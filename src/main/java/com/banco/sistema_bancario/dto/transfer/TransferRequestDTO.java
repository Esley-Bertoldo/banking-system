
package com.banco.sistema_bancario.dto.transfer;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class TransferRequestDTO {

    @NotBlank
    @Pattern(regexp = "\\d{11}", message = "CPF deve conter 11 dígitos")
    private String originCpf;

    @NotBlank
    @Pattern(regexp = "\\d{11}", message = "CPF deve conter 11 dígitos")
    private String destinationCpf;

    @NotNull
    @DecimalMin(value = "0.01", message = "O valor mínimo da transferência é R$ 0,01")
    private BigDecimal amount;

    @Size(max = 255)
    private String description;

    @Pattern(regexp = "\\d{4}", message = "O PIN deve conter 4 dígitos")
    private String transactionPin;

    public String getOriginCpf() {
        return originCpf;
    }

    public void setOriginCpf(String originCpf) {
        this.originCpf = originCpf;
    }

    public String getDestinationCpf() {
        return destinationCpf;
    }

    public void setDestinationCpf(String destinationCpf) {
        this.destinationCpf = destinationCpf;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTransactionPin() {
        return transactionPin;
    }

    public void setTransactionPin(String transactionPin) {
        this.transactionPin = transactionPin;
    }
}
