package be.labil.restapp.data;

import be.labil.restapp.domain.entities.Etudiant;
import be.labil.restapp.domain.entities.Matiere;
import be.labil.restapp.domain.entities.Note;
import be.labil.restapp.domain.entities.UniteEnseignement;
import be.labil.restapp.repositories.IEtudiantRepository;
import be.labil.restapp.repositories.IMatiereRepository;
import be.labil.restapp.repositories.INoteRepository;
import be.labil.restapp.repositories.IUniteEnseignementRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@AllArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private static final String MASTER_INFORMATIQUE = "Master en Informatique";
    private static final String MASTER_DATA_SCIENCE = "Master en Data Science";

    private final IUniteEnseignementRepository ueRepository;
    private final IMatiereRepository matiereRepository;
    private final IEtudiantRepository etudiantRepository;
    private final INoteRepository noteRepository;

    @Override
    public void run(String... args) {
        // Vérifier si la base de données contient déjà des données
        if (etudiantRepository.count() > 0) {
            log.info("Base de données déjà initialisée - seeding ignoré");
            return;
        }

        log.info("Initialisation des données de test...");

        // Création des Unités d'Enseignement
        UniteEnseignement ueFondamentales = createUE("UE-FOND", "Matières Fondamentales");
        UniteEnseignement ueInformatique = createUE("UE-INFO", "Informatique");
        UniteEnseignement ueGestion = createUE("UE-GEST", "Gestion et Communication");

        // Création des Matières - UE Fondamentales
        Matiere theorie = createMatiere("GRAPH01", "Théorie des graphes", 1, ueFondamentales);
        Matiere algo = createMatiere("ALGO01", "Algorithmique et programmation", 3, ueFondamentales);
        Matiere math = createMatiere("MATH01", "Mathématiques discrètes", 2, ueFondamentales);
        Matiere logique = createMatiere("LOG01", "Logique formelle", 2, ueFondamentales);

        // Création des Matières - UE Informatique
        Matiere java = createMatiere("JAVA01", "Programmation Java", 4, ueInformatique);
        Matiere bdd = createMatiere("BDD01", "Bases de données", 3, ueInformatique);
        Matiere web = createMatiere("WEB01", "Développement Web", 2, ueInformatique);
        Matiere reseau = createMatiere("RES01", "Réseaux informatiques", 2, ueInformatique);

        // Création des Matières - UE Gestion
        Matiere gestionProjet = createMatiere("GPRO01", "Gestion de projet", 2, ueGestion);
        Matiere communication = createMatiere("COM01", "Communication professionnelle", 1, ueGestion);

        // Création des Étudiants (noms belges francophones)
        Etudiant antoine = createEtudiant("M0001", "Dubois", "Antoine", MASTER_INFORMATIQUE);
        Etudiant amelie = createEtudiant("M0002", "Lemaire", "Amélie", MASTER_INFORMATIQUE);
        Etudiant julien = createEtudiant("M0003", "Peeters", "Julien", MASTER_DATA_SCIENCE);
        Etudiant charlotte = createEtudiant("M0004", "Claessens", "Charlotte", MASTER_INFORMATIQUE);
        Etudiant maxime = createEtudiant("M0005", "Willems", "Maxime", MASTER_DATA_SCIENCE);
        Etudiant camille = createEtudiant("M0006", "Janssens", "Camille", MASTER_INFORMATIQUE);
        Etudiant nicolas = createEtudiant("M0007", "Maes", "Nicolas", MASTER_DATA_SCIENCE);
        Etudiant sophie = createEtudiant("M0008", "Lambert", "Sophie", MASTER_INFORMATIQUE);

        // Notes pour Antoine - Moyenne ~12.5 -> REUSSITE
        createNote(antoine, theorie, 11.0);
        createNote(antoine, algo, 13.0);
        createNote(antoine, math, 12.0);
        createNote(antoine, logique, 14.0);
        createNote(antoine, java, 13.0);
        createNote(antoine, bdd, 12.0);
        createNote(antoine, web, 11.0);
        createNote(antoine, reseau, 13.0);
        createNote(antoine, gestionProjet, 14.0);
        createNote(antoine, communication, 12.0);

        // Notes pour Amélie - Excellente étudiante, Moyenne ~16.5 -> REUSSITE
        createNote(amelie, theorie, 17.0);
        createNote(amelie, algo, 18.0);
        createNote(amelie, math, 16.0);
        createNote(amelie, logique, 15.0);
        createNote(amelie, java, 17.0);
        createNote(amelie, bdd, 16.0);
        createNote(amelie, web, 18.0);
        createNote(amelie, reseau, 15.0);
        createNote(amelie, gestionProjet, 16.0);
        createNote(amelie, communication, 17.0);

        // Notes pour Julien - En difficulté, Moyenne ~8.5 -> ECHEC
        createNote(julien, theorie, 7.0);
        createNote(julien, algo, 9.0);
        createNote(julien, math, 6.0);
        createNote(julien, logique, 8.0);
        createNote(julien, java, 10.0);
        createNote(julien, bdd, 9.0);
        createNote(julien, web, 8.0);
        createNote(julien, reseau, 7.0);
        createNote(julien, gestionProjet, 11.0);
        createNote(julien, communication, 10.0);

        // Notes pour Charlotte - Moyenne ~11.0 -> REUSSITE (juste)
        createNote(charlotte, theorie, 10.0);
        createNote(charlotte, algo, 11.0);
        createNote(charlotte, math, 10.0);
        createNote(charlotte, logique, 12.0);
        createNote(charlotte, java, 11.0);
        createNote(charlotte, bdd, 12.0);
        createNote(charlotte, web, 10.0);
        createNote(charlotte, reseau, 11.0);
        createNote(charlotte, gestionProjet, 12.0);
        createNote(charlotte, communication, 11.0);

        // Notes pour Maxime - Moyenne ~9.5 -> ECHEC (de peu)
        createNote(maxime, theorie, 8.0);
        createNote(maxime, algo, 10.0);
        createNote(maxime, math, 9.0);
        createNote(maxime, logique, 10.0);
        createNote(maxime, java, 11.0);
        createNote(maxime, bdd, 9.0);
        createNote(maxime, web, 8.0);
        createNote(maxime, reseau, 10.0);
        createNote(maxime, gestionProjet, 10.0);
        createNote(maxime, communication, 9.0);

        // Notes pour Camille - Bonne étudiante, Moyenne ~14.0 -> REUSSITE
        createNote(camille, theorie, 13.0);
        createNote(camille, algo, 15.0);
        createNote(camille, math, 14.0);
        createNote(camille, logique, 13.0);
        createNote(camille, java, 15.0);
        createNote(camille, bdd, 14.0);
        createNote(camille, web, 13.0);
        createNote(camille, reseau, 14.0);
        createNote(camille, gestionProjet, 15.0);
        createNote(camille, communication, 14.0);

        // Notes pour Nicolas - Moyenne ~7.5 -> ECHEC
        createNote(nicolas, theorie, 6.0);
        createNote(nicolas, algo, 8.0);
        createNote(nicolas, math, 5.0);
        createNote(nicolas, logique, 7.0);
        createNote(nicolas, java, 9.0);
        createNote(nicolas, bdd, 8.0);
        createNote(nicolas, web, 7.0);
        createNote(nicolas, reseau, 6.0);
        createNote(nicolas, gestionProjet, 10.0);
        createNote(nicolas, communication, 9.0);

        // Notes pour Sophie - Très bonne, Moyenne ~15.0 -> REUSSITE
        createNote(sophie, theorie, 14.0);
        createNote(sophie, algo, 16.0);
        createNote(sophie, math, 15.0);
        createNote(sophie, logique, 14.0);
        createNote(sophie, java, 16.0);
        createNote(sophie, bdd, 15.0);
        createNote(sophie, web, 14.0);
        createNote(sophie, reseau, 15.0);
        createNote(sophie, gestionProjet, 16.0);
        createNote(sophie, communication, 15.0);

        log.info("Données de test initialisées avec succès !");
        log.info("  - {} UE créées", ueRepository.count());
        log.info("  - {} matières créées", matiereRepository.count());
        log.info("  - {} étudiants créés", etudiantRepository.count());
        log.info("  - {} notes créées", noteRepository.count());
    }

    private UniteEnseignement createUE(String code, String nom) {
        UniteEnseignement ue = new UniteEnseignement();
        ue.setCode(code);
        ue.setNom(nom);
        return ueRepository.save(ue);
    }

    private Matiere createMatiere(String code, String nom, int credits, UniteEnseignement ue) {
        Matiere matiere = new Matiere();
        matiere.setCode(code);
        matiere.setNom(nom);
        matiere.setCredits(credits);
        matiere.setUniteEnseignement(ue);
        return matiereRepository.save(matiere);
    }

    private Etudiant createEtudiant(String matricule, String nom, String prenom, String masterType) {
        Etudiant etudiant = new Etudiant();
        etudiant.setMatricule(matricule);
        etudiant.setNom(nom);
        etudiant.setPrenom(prenom);
        etudiant.setMasterType(masterType);
        return etudiantRepository.save(etudiant);
    }

    private Note createNote(Etudiant etudiant, Matiere matiere, Double valeur) {
        Note note = new Note();
        note.setEtudiant(etudiant);
        note.setMatiere(matiere);
        note.setValeur(valeur);
        return noteRepository.save(note);
    }
}
