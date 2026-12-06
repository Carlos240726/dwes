package daw2.dwes.examen.model.dto;

import daw2.dwes.examen.model.Jugador;
import daw2.dwes.examen.model.Liga;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class EquipoDTO {
    private Long id;
    @NotBlank(message = "El nombre tiene que tener algun valor, no solo espacios")
    @NotNull(message = "El nombre no puede estar vacio")
    private String name;
    private LocalDate foundation;
    private Liga league;
    private List<Jugador> jugadores;
    private Jugador capitan;
}
