package daw2.dwes.examen.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "jugador")
@Getter
@Setter
public class Player {

    @Id
    @Column(length = 9)
    private String dni;

    @Column(name = "nombre", nullable = false)
    private String name;

    @Column(name = "salario", nullable = false)
    private BigDecimal salary;

    @Column(name = "dorsal", nullable = false)
    private int jerseyNumber;

    @ManyToOne(optional = false)
    @JoinColumn(name = "equipo_id", nullable = false)
    private Team team;

    @OneToOne(mappedBy = "captain")
    private Team captainedTeam;
}
