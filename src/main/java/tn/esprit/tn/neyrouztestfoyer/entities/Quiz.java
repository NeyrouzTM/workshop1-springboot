package tn.esprit.tn.neyrouztestfoyer.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.xml.crypto.Data;
import java.time.LocalDate;
import java.util.List;

@Getter
@Entity

@AllArgsConstructor
@NoArgsConstructor
public class Quiz {
    public int getIdQuiz() {
        return idQuiz;
    }

    public void setIdQuiz(int idQuiz) {
        this.idQuiz = idQuiz;
    }

    public String getTitreQuiz() {
        return titreQuiz;
    }

    public void setTitreQuiz(String titreQuiz) {
        this.titreQuiz = titreQuiz;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public LocalDate getDateQuiz() {
        return dateQuiz;
    }


    public void setDateQuiz(LocalDate dateQuiz) {
        this.dateQuiz = dateQuiz;
    }

    public List<Question> getListequestions() {
        return listequestions;
    }

    public void setListequestions(List<Question> listequestions) {
        this.listequestions = listequestions;
    }

    public List<Candidat> getListeCandidat() {
        return listeCandidat;
    }

    public void setListeCandidat(List<Candidat> listeCandidat) {
        this.listeCandidat = listeCandidat;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idQuiz ;
    private String titreQuiz ;
    private String specialite ;
    private LocalDate dateQuiz ;
    @JsonIgnore
    @OneToMany(mappedBy="quiz")
    List<Question> listequestions ;
    @JsonIgnore
    @ManyToMany
    List<Candidat> listeCandidat ;



}
