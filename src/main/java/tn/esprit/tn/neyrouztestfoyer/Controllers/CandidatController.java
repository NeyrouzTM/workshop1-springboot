package tn.esprit.tn.neyrouztestfoyer.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tn.neyrouztestfoyer.entities.Candidat;
import tn.esprit.tn.neyrouztestfoyer.services.IService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Candidat")
public class CandidatController {
    IService candidatService;
    @PostMapping("/ajouter")
    public Candidat ajouterCandidat(@RequestBody Candidat candidat) {
        return candidatService.ajouterCandidat(candidat);
    }
}
