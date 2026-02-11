package be.labil.restapp.domain.dtos;

import lombok.Value;

import java.io.Serializable;

@Value
public class DeliberationDto implements Serializable {
    private static final long serialVersionUID = 1L;

    Long etudiantId;
    String matricule;
    String nom;
    String prenom;
    Double moyenne;
    String resultat; // "REUSSITE" ou "ECHEC"
}
