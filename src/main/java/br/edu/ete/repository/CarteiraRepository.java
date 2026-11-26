package br.edu.ete.repository;
import br.edu.ete.model.Carteira;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CarteiraRepository extends JpaRepository<Carteira, Long> {
    
}
