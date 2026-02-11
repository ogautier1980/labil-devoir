package be.labil.restapp.controllers;

import be.labil.restapp.domain.dtos.MatiereDto;
import be.labil.restapp.services.IMatiereService;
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

@Tag(name = "Matière", description = "L'api des matières")
@RestController
@RequestMapping("/api/matiere")
@AllArgsConstructor
public class MatiereController {

    private final IMatiereService matiereService;

    @Operation(summary = "Création d'une matière", description = "Crée une nouvelle matière")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Matière créée avec succès")
    })
    @PostMapping(value = "/create", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    MatiereDto create(@Valid @RequestBody MatiereDto matiereDto) {
        return matiereService.insert(matiereDto);
    }

    @Operation(summary = "Récupération de la liste des matières",
            description = "Retourne la liste de toutes les matières")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Opération réussie")
    })
    @GetMapping(value = "/list", produces = "application/json")
    List<MatiereDto> read() {
        return matiereService.list();
    }

    @Operation(summary = "Mise à jour d'une matière", description = "Met à jour les informations d'une matière")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Opération réussie")
    })
    @PutMapping(value = "/update/{id}", produces = "application/json")
    MatiereDto update(@PathVariable Long id, @Valid @RequestBody MatiereDto matiereDto) {
        return matiereService.update(id, matiereDto);
    }

    @Operation(summary = "Suppression d'une matière", description = "Supprime une matière par son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Matière supprimée avec succès")
    })
    @DeleteMapping("/delete/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id) {
        matiereService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
