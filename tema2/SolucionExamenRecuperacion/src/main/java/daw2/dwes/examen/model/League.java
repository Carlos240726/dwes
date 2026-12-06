package daw2.dwes.examen.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum League {
    FIRST("Primera"),
    SECOND("Segunda"),
    THIRD("Tercera");

    private final String label;
}
