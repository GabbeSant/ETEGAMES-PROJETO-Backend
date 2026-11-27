package br.edu.ete.service;

import br.edu.ete.model.*;
import br.edu.ete.repository.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CompraServiceTest {

    @Mock
    UsuarioRepository usuarios;

    @Mock
    JogoRepository jogos;

    @InjectMocks
    CompraService service;

    private Usuario usuario;
    private Jogo jogo;

    @BeforeEach
    void preparar() {

        usuario = new Usuario();
        usuario.setUsername("jogador");
        usuario.getCarteira()
                .setSaldo(new BigDecimal("100.00"));

        jogo = new Jogo();
        jogo.setId(1L);
        jogo.setTitulo("Half-Life 3");
        jogo.setPreco(new BigDecimal("59.90"));
    }

    @Test
    void deveComprarJogo() {

        when(usuarios.findByUsername("jogador"))
                .thenReturn(Optional.of(usuario));

        when(jogos.findById(1L))
                .thenReturn(Optional.of(jogo));

        service.comprar("jogador", 1L);

        assertEquals(new BigDecimal("40.10"),
                usuario.getCarteira().getSaldo());

        assertTrue(usuario.getJogos().contains(jogo));

        verify(usuarios).save(usuario);
    }

    @Test
    void deveRejeitarSaldoInsuficiente() {

        usuario.getCarteira().setSaldo(BigDecimal.TEN);

        when(usuarios.findByUsername("jogador"))
                .thenReturn(Optional.of(usuario));

        when(jogos.findById(1L))
                .thenReturn(Optional.of(jogo));

        ResponseStatusException erro = assertThrows(
                ResponseStatusException.class,
                () -> service.comprar("jogador", 1L));

        assertEquals(HttpStatus.BAD_REQUEST,
                erro.getStatusCode());

        verify(usuarios, never()).save(any());
    }

    @Test
    void deveImpedirCompraDuplicada() {

        usuario.getJogos().add(jogo);

        when(usuarios.findByUsername("jogador"))
                .thenReturn(Optional.of(usuario));

        when(jogos.findById(1L))
                .thenReturn(Optional.of(jogo));

        ResponseStatusException erro = assertThrows(
                ResponseStatusException.class,
                () -> service.comprar("jogador", 1L));

        assertEquals(HttpStatus.CONFLICT,
                erro.getStatusCode());

        verify(usuarios, never()).save(any());
    }

    @Test
    void deveRejeitarJogoInexistente() {

        when(usuarios.findByUsername("jogador"))
                .thenReturn(Optional.of(usuario));

        when(jogos.findById(99L))
                .thenReturn(Optional.empty());

        ResponseStatusException erro = assertThrows(
                ResponseStatusException.class,
                () -> service.comprar("jogador", 99L));

        assertEquals(HttpStatus.NOT_FOUND,
                erro.getStatusCode());
    }

    @Test
    void deveDepositarValorPositivo() {

        when(usuarios.findByUsername("jogador"))
                .thenReturn(Optional.of(usuario));

        BigDecimal saldo = service.depositar(
                "jogador", new BigDecimal("50.00"));

        assertEquals(new BigDecimal("150.00"), saldo);

        verify(usuarios).save(usuario);
    }

    @Test
    void deveRejeitarDepositoZero() {

        assertThrows(ResponseStatusException.class,
                () -> service.depositar(
                        "jogador", BigDecimal.ZERO));

        verify(usuarios, never()).save(any());
    }

    @Test
    void deveRejeitarDepositoNegativo() {

        assertThrows(ResponseStatusException.class,
                () -> service.depositar(
                        "jogador", new BigDecimal("-50")));
    }
}