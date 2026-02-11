package be.labil.restapp.controllers;

import be.labil.restapp.domain.dtos.DeliberationDto;
import be.labil.restapp.domain.dtos.EtudiantDto;
import be.labil.restapp.services.IEtudiantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Etudiant", description = "L'api des étudiants")
@RestController
@RequestMapping("/api/etudiant")
@AllArgsConstructor
public class EtudiantController {

    private final IEtudiantService etudiantService;

    @Operation(summary = "Création d'un étudiant", description = "Crée un nouvel étudiant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Étudiant créé avec succès")
    })
    @PostMapping(value = "/create", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    EtudiantDto create(@Valid @RequestBody EtudiantDto etudiantDto) {
        return etudiantService.insert(etudiantDto);
    }

    @Operation(summary = "Récupération de la liste des étudiants",
            description = "Retourne la liste de tous les étudiants avec leurs matricules")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Opération réussie")
    })
    @GetMapping(value = "/list", produces = "application/json")
    List<EtudiantDto> read() {
        return etudiantService.list();
    }

    @Operation(summary = "Mise à jour d'un étudiant", description = "Met à jour les informations d'un étudiant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Opération réussie")
    })
    @PutMapping(value = "/update/{id}", produces = "application/json")
    EtudiantDto update(@PathVariable Long id, @Valid @RequestBody EtudiantDto etudiantDto) {
        return etudiantService.update(id, etudiantDto);
    }

    @Operation(summary = "Suppression d'un étudiant", description = "Supprime un étudiant par son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Étudiant supprimé avec succès")
    })
    @DeleteMapping("/delete/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id) {
        etudiantService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Délibération d'un étudiant",
            description = "Calcule la moyenne pondérée et détermine le résultat (REUSSITE/ECHEC)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Opération réussie")
    })
    @GetMapping(value = "/deliberer/{id}", produces = "application/json")
    DeliberationDto deliberer(@PathVariable Long id) {
        return etudiantService.deliberer(id);
    }

    @Operation(summary = "Délibération de tous les étudiants",
            description = "Calcule la moyenne pondérée et détermine le résultat pour tous les étudiants")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Opération réussie")
    })
    @GetMapping(value = "/deliberer", produces = "application/json")
    List<DeliberationDto> delibererTous() {
        return etudiantService.delibererTous();
    }
}
