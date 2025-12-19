package tn.esprit.tn.neyrouztestfoyer.services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tn.neyrouztestfoyer.entities.Candidat;
import tn.esprit.tn.neyrouztestfoyer.entities.Niveau;
import tn.esprit.tn.neyrouztestfoyer.entities.Quiz;
import tn.esprit.tn.neyrouztestfoyer.repositories.CandidatRepository;
import tn.esprit.tn.neyrouztestfoyer.repositories.QuizRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class ServiceImplementation implements IService {
    @Autowired
    CandidatRepository candidatRepository;
    @Autowired
    QuizRepository quizRepository;
    @Override
    public Candidat ajouterCandidat(Candidat candidat) {
        return candidatRepository.save(candidat);

    }

    @Override
    public Quiz ajouterQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    @Override
    public Quiz affecterQuizCandidat(String titreQuiz, Integer idCandidat) {
        Quiz quiz = quizRepository.findByTitreQuiz(titreQuiz);
        Candidat candidat = candidatRepository.findById(idCandidat).orElse(null);
        quiz.getListeCandidat().add(candidat);
        return quizRepository.save(quiz);
    }

    @Override
    public List<Candidat> recupererCandidat(String specialite, Niveau niveau) {
            List<Candidat> candidatsparspecialite = candidatRepository.findByListeQuizSpecialite(specialite);
            List<Candidat> candidats = new ArrayList<>();
            for (Candidat candidat : candidatsparspecialite) {
                if (candidat.getNiveau().equals(niveau)) {
                    candidats.add(candidat);
                }
            }
            return candidats;

    }
}
