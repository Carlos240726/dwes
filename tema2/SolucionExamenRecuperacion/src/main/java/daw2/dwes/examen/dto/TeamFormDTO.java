package daw2.dwes.examen.dto;

import daw2.dwes.examen.model.League;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Getter
@Setter
public class TeamFormDTO {

    @NotBlank(message = "Introduce el nombre del equipo.")
    private String name;

    @NotNull(message = "Introduce la fecha de fundación.")
    @PastOrPresent(message = "La fecha de fundación no puede ser futura.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate foundingDate;

    @NotNull(message = "Selecciona una liga.")
    private League league;
}
