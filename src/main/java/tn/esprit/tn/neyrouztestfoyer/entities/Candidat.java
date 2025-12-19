package tn.esprit.tn.neyrouztestfoyer.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
@Setter
@Getter
@Entity
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Candidat {
    public Integer getIdCandidat() {
        return idCandidat;
    }

    public void setIdCandidat(Integer idCandidat) {
        this.idCandidat = idCandidat;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Integer getNbQuiz() {
        return nbQuiz;
    }

    public void setNbQuiz(Integer nbQuiz) {
        this.nbQuiz = nbQuiz;
    }

    public Niveau getNiveau() {
        return niveau;
    }

    public void setNiveau(Niveau niveau) {
        this.niveau = niveau;
    }

    public List<Quiz> getListeQuiz() {
        return listeQuiz;
    }

    public void setListeQuiz(List<Quiz> listeQuiz) {
        this.listeQuiz = listeQuiz;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCandidat;
    private String nom;
    private String prenom;
    private Integer nbQuiz  ;
    @Enumerated(EnumType.STRING)
    private Niveau niveau ;

    @ManyToMany(mappedBy = "listeCandidat")
    List<Quiz> listeQuiz ;

}
