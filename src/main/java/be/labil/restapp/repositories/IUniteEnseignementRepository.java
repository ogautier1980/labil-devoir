package be.labil.restapp.repositories;

import be.labil.restapp.domain.entities.UniteEnseignement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUniteEnseignementRepository extends JpaRepository<UniteEnseignement, Long> {
}
