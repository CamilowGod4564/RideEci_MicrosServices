package edu.dosw.ms.domain.valueobjects;

import lombok.Value;
import lombok.NonNull;
import java.util.regex.Pattern;

@Value
public class Email {
    private static final Pattern PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    @NonNull String valor;

    public Email(@NonNull String valor) {
        if (!PATTERN.matcher(valor).matches()) {
            throw new IllegalArgumentException("Email inválido: " + valor);
        }
        if (!valor.toLowerCase().endsWith("@escuela.edu.co")) {
            throw new IllegalArgumentException("Debe usar correo institucional @escuela.edu.co");
        }
        this.valor = valor.toLowerCase();
    }
}