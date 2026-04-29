package edu.dosw.ms.domain.valueobjects;


import lombok.Value;
import lombok.NonNull;

@Value
public class Identificacion {
    @NonNull String tipo;
    @NonNull String numero;

    public Identificacion(@NonNull String tipo, @NonNull String numero) {
        if (!numero.matches("\\d+")) {
            throw new IllegalArgumentException("El número solo debe contener dígitos");
        }
        this.tipo = tipo;
        this.numero = numero;
    }

    public String getCompleto() {
        return tipo + ": " + numero;
    }
}