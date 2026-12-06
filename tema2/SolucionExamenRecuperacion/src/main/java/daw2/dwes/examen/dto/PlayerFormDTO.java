package daw2.dwes.examen.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class PlayerFormDTO {

    @NotBlank(message = "Introduce el DNI.")
    @Size(min = 9, max = 9, message = "El DNI debe tener 9 caracteres.")
    private String dni;

    @NotBlank(message = "Introduce el nombre del jugador.")
    private String name;

    @NotNull(message = "Introduce el salario.")
    @DecimalMin(value = "0", message = "El salario debe ser mayor o igual que 0.")
    private BigDecimal salary;

    @NotNull(message = "Introduce el dorsal.")
    @Min(value = 1, message = "El dorsal debe estar entre 1 y 99.")
    @Max(value = 99, message = "El dorsal debe estar entre 1 y 99.")
    private Integer jerseyNumber;

    @NotNull(message = "Selecciona un equipo.")
    private Long teamId;
}
