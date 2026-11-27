package br.edu.ete.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import java.math.BigDecimal;

public record DepositoRequest(

        @NotNull
        @DecimalMin("0.01")
        BigDecimal valor

) {}