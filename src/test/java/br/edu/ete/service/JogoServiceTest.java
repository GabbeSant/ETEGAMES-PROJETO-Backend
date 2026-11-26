package br.edu.ete.service;

import br.edu.ete.model.*;
import br.edu.ete.repository.*;
import br.edu.ete.dto.JogoRequest;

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
class JogoServiceTest {

    @Mock
    JogoRepository repository;

    @Mock
    CategoriaRepository categorias;

    @Mock
    UsuarioRepository usuarios;

    @InjectMocks
    JogoService service;

    @Test
    void deveCadastrarJogo() {

        Categoria categoria = new Categoria();

        when(categorias.findById(1L))
                .thenReturn(Optional.of(categoria));

        when(repository.save(any(Jogo.class)))
                .thenAnswer(i -> i.getArgument(0));

        Jogo resultado = service.cadastrar(
                new JogoRequest(
                        "Portal 3", "Demo",
                        new BigDecimal("50.00"), 1L));

        assertEquals("Portal 3", resultado.getTitulo());
        assertEquals(categoria, resultado.getCategoria());

        verify(repository).save(any(Jogo.class));
    }

    @Test
    void deveRejeitarCategoriaInexistente() {

        when(categorias.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class,
                () -> service.cadastrar(
                        new JogoRequest(
                                "Portal 3", "Demo",
                                BigDecimal.TEN, 99L)));

        verify(repository, never()).save(any());
    }

    @Test
    void deveAtualizarJogo() {

        Jogo jogo = new Jogo();
        jogo.setId(1L);

        Categoria categoria = new Categoria();

        when(repository.findById(1L))
                .thenReturn(Optional.of(jogo));

        when(categorias.findById(1L))
                .thenReturn(Optional.of(categoria));

        when(repository.save(jogo)).thenReturn(jogo);

        Jogo resultado = service.atualizar(1L,
                new JogoRequest(
                        "Half-Life 3", "Edicao fisica",
                        new BigDecimal("79.90"), 1L));

        assertEquals("Half-Life 3", resultado.getTitulo());
        assertEquals(new BigDecimal("79.90"), resultado.getPreco());

        verify(repository).save(jogo);
    }

    @Test
    void deveExcluirJogo() {

        Jogo jogo = new Jogo();
        jogo.setId(1L);

        when(repository.findById(1L))
                .thenReturn(Optional.of(jogo));

        when(usuarios.existsByJogos_Id(1L))
                .thenReturn(false);

        service.excluir(1L);

        verify(repository).delete(jogo);
    }

    @Test
    void deveImpedirExclusaoDeJogoAdquirido() {

        Jogo jogo = new Jogo();
        jogo.setId(1L);

        when(repository.findById(1L))
                .thenReturn(Optional.of(jogo));

        when(usuarios.existsByJogos_Id(1L))
                .thenReturn(true);

        ResponseStatusException erro = assertThrows(
                ResponseStatusException.class,
                () -> service.excluir(1L));

        assertEquals(HttpStatus.CONFLICT, erro.getStatusCode());

        verify(repository, never()).delete(any());
    }

    @Test
    void deveRejeitarJogoInexistente() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        ResponseStatusException erro = assertThrows(
                ResponseStatusException.class,
                () -> service.buscar(99L));

        assertEquals(HttpStatus.NOT_FOUND, erro.getStatusCode());
    }
}