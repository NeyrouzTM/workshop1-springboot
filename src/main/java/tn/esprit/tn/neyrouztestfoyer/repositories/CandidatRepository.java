package tn.esprit.tn.neyrouztestfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tn.neyrouztestfoyer.entities.Candidat;
import tn.esprit.tn.neyrouztestfoyer.entities.Niveau;

import java.util.List;

@Repository
public interface CandidatRepository extends JpaRepository<Candidat, Integer> {
    List<Candidat> findByListeQuizSpecialite(String specialite);
    List<Candidat> findByNiveau(Niveau niveau);
}
