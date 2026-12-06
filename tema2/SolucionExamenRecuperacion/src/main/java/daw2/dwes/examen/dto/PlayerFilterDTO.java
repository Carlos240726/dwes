package daw2.dwes.examen.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlayerFilterDTO {

    private String prefix = "";

    public String getSearchPrefix() {
        return prefix.strip();
    }
}
