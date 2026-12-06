package daw2.dwes.examen.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "jugadores")
@Getter @Setter
public class Jugador {
    @Id
    @Column(name = "dni",length = 9)
    private String dni;

    @Column(name = "name")
    private String name;

    @Column(name = "salario")
    private Float salario;

    @Column(name = "dorsal")
    private Integer dorsal;

    @ManyToOne
    @JoinColumn(name = "equipo_id")
    private Equipo equipo;

    @OneToOne(mappedBy = "jugador")
    private Equipo capitan;

}
