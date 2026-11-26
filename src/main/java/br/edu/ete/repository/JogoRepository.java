package br.edu.ete.repository;
import br.edu.ete.model.Jogo;
import org.springframework.data.jpa.repository.JpaRepository;
public interface JogoRepository extends JpaRepository<Jogo, Long> {
    java.util.List<Jogo> findByTituloContainingIgnoreCase(String titulo);
}
