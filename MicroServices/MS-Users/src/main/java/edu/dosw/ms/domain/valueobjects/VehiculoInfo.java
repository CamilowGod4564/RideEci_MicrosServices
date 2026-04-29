package edu.dosw.ms.domain.valueobjects;


import lombok.Value;
import lombok.NonNull;

@Value
public class VehiculoInfo {
    @NonNull String tipo;
    @NonNull String color;
    @NonNull String modelo;
    @NonNull String matricula;
    String fotoUrl;

    public VehiculoInfo(@NonNull String tipo, @NonNull String color,
                        @NonNull String modelo, @NonNull String matricula,
                        String fotoUrl) {
        if (!matricula.matches("[A-Z0-9]{6,7}")) {
            throw new IllegalArgumentException("Formato de matrícula inválido");
        }
        this.tipo = tipo;
        this.color = color;
        this.modelo = modelo;
        this.matricula = matricula.toUpperCase();
        this.fotoUrl = fotoUrl;
    }
}