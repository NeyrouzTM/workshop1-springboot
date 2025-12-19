package tn.esprit.tn.neyrouztestfoyer.services;

import tn.esprit.tn.neyrouztestfoyer.entities.Candidat;
import tn.esprit.tn.neyrouztestfoyer.entities.Niveau;
import tn.esprit.tn.neyrouztestfoyer.entities.Quiz;

import java.util.List;

public interface IService {
    public Candidat ajouterCandidat(Candidat candidat);
    public Quiz ajouterQuiz(Quiz quiz) ;
    public Quiz affecterQuizCandidat(String titreQuiz, Integer idCandidat) ;
    public List<Candidat> recupererCandidat (String specialite, Niveau niveau) ;
}
