package tn.esprit.tn.neyrouztestfoyer.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tn.neyrouztestfoyer.entities.Candidat;
import tn.esprit.tn.neyrouztestfoyer.entities.Niveau;
import tn.esprit.tn.neyrouztestfoyer.entities.Quiz;
import tn.esprit.tn.neyrouztestfoyer.services.IService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Quiz")
public class QuizController {
    IService QuizService;

    @PostMapping("/ajouter")
    public Quiz ajouterQuiz(Quiz quiz) {
        return QuizService.ajouterQuiz(quiz);
    }
    @PutMapping("/affecter/{titreQuiz}/{idCandidat}")
    public Quiz affecterQuizCandidat(@PathVariable String titreQuiz, @PathVariable Integer idCandidat) {
        return QuizService.affecterQuizCandidat(titreQuiz, idCandidat);
    }
    @GetMapping("recupercandidats/{specialite}/{niveau}")
    public List<Candidat> recupererCandidat(@PathVariable String specialite,@PathVariable Niveau niveau) {
        return QuizService.recupererCandidat(specialite, niveau);
    }
}
