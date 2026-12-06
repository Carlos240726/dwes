package daw2.dwes.examen.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "equipos")
@Data
public class Equipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "foundation")
    private LocalDate foundation;

    @Enumerated(EnumType.STRING)
    @Column(name = "league")
    private Liga league;

    @OneToMany(mappedBy = "equipo")
    private List<Jugador> jugadores;

    @OneToOne(optional = true)
    @JoinColumn(name = "capitan")
    private Jugador jugador;
}
