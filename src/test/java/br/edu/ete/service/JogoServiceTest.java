package br.edu.ete.service;
import br.edu.ete.model.*;
import br.edu.ete.repository.*;
import br.edu.ete.dto.JogoRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.Optional;
import org.springframework.web.server.ResponseStatusException;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class JogoServiceTest {
    @Mock JogoRepository repository;
    @Mock CategoriaRepository categorias;
    @InjectMocks JogoService service;
    @Test void deveCadastrarJogo() {
        Categoria categoria = new Categoria();
        when(categorias.findById(1L)).thenReturn(Optional.of(categoria));
        when(repository.save(any(Jogo.class))).thenAnswer(i -> i.getArgument(0));
        Jogo resultado = service.cadastrar(new JogoRequest("Portal 3", "Demo", new BigDecimal("50.00"), 1L));
        assertEquals("Portal 3", resultado.getTitulo());
        assertEquals(categoria, resultado.getCategoria());
        verify(repository).save(any(Jogo.class));
    }
    @Test void deveRejeitarCategoriaInexistente() {
        when(categorias.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResponseStatusException.class, () -> service.cadastrar(new JogoRequest("Portal 3", "Demo", BigDecimal.TEN, 99L)));
        verify(repository, never()).save(any());
    }
}
