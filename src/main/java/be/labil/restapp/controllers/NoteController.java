package be.labil.restapp.controllers;

import be.labil.restapp.domain.dtos.NoteDto;
import be.labil.restapp.services.INoteService;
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

@Tag(name = "Note", description = "L'api des notes")
@RestController
@RequestMapping("/api/note")
@AllArgsConstructor
public class NoteController {

    private final INoteService noteService;

    @Operation(summary = "Création d'une note", description = "Crée une nouvelle note pour un étudiant dans une matière")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Note créée avec succès")
    })
    @PostMapping(value = "/create", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    NoteDto create(@Valid @RequestBody NoteDto noteDto) {
        return noteService.insert(noteDto);
    }

    @Operation(summary = "Récupération de la liste des notes",
            description = "Retourne la liste de toutes les notes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Opération réussie")
    })
    @GetMapping(value = "/list", produces = "application/json")
    List<NoteDto> read() {
        return noteService.list();
    }

    @Operation(summary = "Récupération des notes d'un étudiant",
            description = "Retourne la liste des notes d'un étudiant spécifique")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Opération réussie")
    })
    @GetMapping(value = "/etudiant/{etudiantId}", produces = "application/json")
    List<NoteDto> listByEtudiant(@PathVariable Long etudiantId) {
        return noteService.listByEtudiant(etudiantId);
    }

    @Operation(summary = "Mise à jour d'une note", description = "Met à jour les informations d'une note")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Opération réussie")
    })
    @PutMapping(value = "/update/{id}", produces = "application/json")
    NoteDto update(@PathVariable Long id, @Valid @RequestBody NoteDto noteDto) {
        return noteService.update(id, noteDto);
    }

    @Operation(summary = "Suppression d'une note", description = "Supprime une note par son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Note supprimée avec succès")
    })
    @DeleteMapping("/delete/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id) {
        noteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
