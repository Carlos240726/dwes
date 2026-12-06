package daw2.dwes.examen.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "equipo")
@Getter
@Setter
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String name;

    @Column(name = "fecha_fundacion", nullable = false)
    private LocalDate foundingDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "liga", nullable = false)
    private League league;

    @OneToMany(mappedBy = "team")
    private List<Player> players = new ArrayList<>();

    @OneToOne
    @JoinColumn(name = "capitan_dni")
    private Player captain;
}
