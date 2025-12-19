package tn.esprit.tn.neyrouztestfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tn.neyrouztestfoyer.entities.Reponse;

@Repository
public interface ReponseRepository extends JpaRepository<Reponse, Integer> {
}
