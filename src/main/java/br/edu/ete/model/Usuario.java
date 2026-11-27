package br.edu.ete.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String username;
    @OneToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "carteira_id", unique = true)
    private Carteira carteira = new Carteira();
    @ManyToMany
    @JoinTable(name = "biblioteca", joinColumns = @JoinColumn(name = "usuario_id"), inverseJoinColumns = @JoinColumn(name = "jogo_id"))
    private java.util.Set<Jogo> jogos = new java.util.HashSet<>();
}
