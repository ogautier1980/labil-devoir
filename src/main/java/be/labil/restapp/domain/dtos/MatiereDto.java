package be.labil.restapp.domain.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Value;

import java.io.Serializable;

@Value
public class MatiereDto implements Serializable {
    private static final long serialVersionUID = 1L;

    Long id;
    @NotNull(message = "Le code ne doit pas être vide")
    String code;
    String nom;
    @NotNull(message = "Les crédits ne doivent pas être vides")
    @Min(value = 1, message = "Le nombre de crédits doit être au minimum 1")
    Integer credits;
    Long uniteEnseignementId;
}
