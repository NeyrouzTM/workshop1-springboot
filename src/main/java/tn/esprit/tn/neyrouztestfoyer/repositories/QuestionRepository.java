package tn.esprit.tn.neyrouztestfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tn.neyrouztestfoyer.entities.Question;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {
}
