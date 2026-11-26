package br.edu.ete.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
@Entity
@Getter @Setter @NoArgsConstructor
public class Categoria {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @OneToMany(mappedBy = "categoria")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private java.util.List<Jogo> jogos = new java.util.ArrayList<>();
}
