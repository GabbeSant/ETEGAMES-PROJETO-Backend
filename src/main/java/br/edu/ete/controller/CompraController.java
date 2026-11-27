package br.edu.ete.controller;

import br.edu.ete.model.Jogo;
import br.edu.ete.dto.DepositoRequest;
import br.edu.ete.service.CompraService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api")
public class CompraController {

    private final CompraService service;

    public CompraController(CompraService service) {
        this.service = service;
    }

    @PostMapping("/compras/{jogoId}")
    public ResponseEntity<Jogo> comprar(
            @PathVariable Long jogoId,
            Authentication authentication) {

        Jogo jogo = service.comprar(
                authentication.getName(), jogoId);

        return ResponseEntity.status(201).body(jogo);
    }

    @GetMapping("/carteira")
    public Map<String, BigDecimal> consultarSaldo(
            Authentication authentication) {

        return Map.of("saldo",
                service.consultarSaldo(authentication.getName()));
    }

    @PostMapping("/carteira/deposito")
    public Map<String, BigDecimal> depositar(
            @Valid @RequestBody DepositoRequest request,
            Authentication authentication) {

        return Map.of("saldo",
                service.depositar(
                        authentication.getName(), request.valor()));
    }

    @GetMapping("/biblioteca")
    public Set<Jogo> biblioteca(Authentication authentication) {

        return service.biblioteca(authentication.getName());
    }
}