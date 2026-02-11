package be.labil.restapp.controllers;

import be.labil.restapp.domain.dtos.UniteEnseignementDto;
import be.labil.restapp.services.IUniteEnseignementService;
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

@Tag(name = "Unité d'Enseignement", description = "L'api des unités d'enseignement")
@RestController
@RequestMapping("/api/ue")
@AllArgsConstructor
public class UniteEnseignementController {

    private final IUniteEnseignementService ueService;

    @Operation(summary = "Création d'une UE", description = "Crée une nouvelle unité d'enseignement")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "UE créée avec succès")
    })
    @PostMapping(value = "/create", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    UniteEnseignementDto create(@Valid @RequestBody UniteEnseignementDto ueDto) {
        return ueService.insert(ueDto);
    }

    @Operation(summary = "Récupération de la liste des UE",
            description = "Retourne la liste de toutes les unités d'enseignement")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Opération réussie")
    })
    @GetMapping(value = "/list", produces = "application/json")
    List<UniteEnseignementDto> read() {
        return ueService.list();
    }

    @Operation(summary = "Mise à jour d'une UE", description = "Met à jour les informations d'une UE")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Opération réussie")
    })
    @PutMapping(value = "/update/{id}", produces = "application/json")
    UniteEnseignementDto update(@PathVariable Long id, @Valid @RequestBody UniteEnseignementDto ueDto) {
        return ueService.update(id, ueDto);
    }

    @Operation(summary = "Suppression d'une UE", description = "Supprime une UE par son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "UE supprimée avec succès")
    })
    @DeleteMapping("/delete/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id) {
        ueService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
