package br.edu.ete.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record JogoRequest(@NotBlank String titulo, String descricao,
    @NotNull @DecimalMin("0.00") BigDecimal preco, @NotNull Long categoriaId) {}
