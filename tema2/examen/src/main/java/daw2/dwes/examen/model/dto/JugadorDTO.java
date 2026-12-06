package daw2.dwes.examen.model.dto;

import daw2.dwes.examen.model.Equipo;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class JugadorDTO {
    @Length(message = "Tiene que tener 9 cifras")
    private String dni;
    @NotNull(message = "No puede tener el nombre vacio")
    @NotBlank(message = "No puede tener solo espacios")
    private String name;
    @Min(value = 0, message = "Tiene que ser mayor a 0")
    private Float salario;
    @Min(value = 1, message = "Tiene que ser superior a 0")
    @Max(value = 99, message = "Tiene que ser inferior a 100")
    private Integer dorsal;
    private Equipo equipo;
    private Equipo capitan;
}
