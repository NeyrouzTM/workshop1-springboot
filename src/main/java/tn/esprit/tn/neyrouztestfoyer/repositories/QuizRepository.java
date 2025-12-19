package tn.esprit.tn.neyrouztestfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tn.neyrouztestfoyer.entities.Quiz;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Integer> {
    Quiz findByTitreQuiz(String titre);

}
