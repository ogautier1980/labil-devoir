package be.labil.restapp.domain.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Value;

import java.io.Serializable;

@Value
public class UniteEnseignementDto implements Serializable {
    private static final long serialVersionUID = 1L;

    Long id;
    @NotNull(message = "Le code ne doit pas être vide")
    String code;
    String nom;
}
