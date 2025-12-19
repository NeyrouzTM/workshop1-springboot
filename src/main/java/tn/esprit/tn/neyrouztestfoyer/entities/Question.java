package tn.esprit.tn.neyrouztestfoyer.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@Setter
@Getter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idQuestion;
    private String libelleQ ;
    @Enumerated(EnumType.STRING)
    private Complexite complexite ;
    @JsonIgnore

    @ManyToOne
    Quiz quiz ;
    @JsonIgnore

    @OneToMany
    List<Reponse> listereponses;
}
