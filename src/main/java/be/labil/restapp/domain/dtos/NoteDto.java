package be.labil.restapp.domain.dtos;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Value;

import java.io.Serializable;

@Value
public class NoteDto implements Serializable {
    private static final long serialVersionUID = 1L;

    Long id;
    @NotNull(message = "La valeur ne doit pas être vide")
    @DecimalMin(value = "0.0", message = "La note doit être supérieure ou égale à 0")
    @DecimalMax(value = "20.0", message = "La note doit être inférieure ou égale à 20")
    Double valeur;
    @NotNull(message = "L'étudiant ne doit pas être vide")
    Long etudiantId;
    @NotNull(message = "La matière ne doit pas être vide")
    Long matiereId;
}
