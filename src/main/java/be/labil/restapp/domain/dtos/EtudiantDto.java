package be.labil.restapp.domain.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Value;

import java.io.Serializable;

@Value
public class EtudiantDto implements Serializable {
    private static final long serialVersionUID = 1L;

    Long id;
    @NotNull(message = "Ce champ ne doit pas être vide")
    String matricule;
    String nom;
    String prenom;
    String masterType;
}
