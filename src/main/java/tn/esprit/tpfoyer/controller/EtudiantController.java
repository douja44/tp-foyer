package tn.esprit.tpfoyer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.entity.Etudiant;
import tn.esprit.tpfoyer.service.interfaces.IEtudiantService;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    private final IEtudiantService service;

    public EtudiantController(IEtudiantService service) {
        this.service = service;
    }

    @GetMapping
    public List<Etudiant> retrieveAllEtudiants() {
        return service.retrieveAllEtudiants();
    }

    @PostMapping("/batch")
    public List<Etudiant> addEtudiants(@RequestBody List<Etudiant> etudiants) {
        return service.addEtudiants(etudiants);
    }

    @PutMapping
    public Etudiant updateEtudiant(@RequestBody Etudiant e) {
        return service.updateEtudiant(e);
    }

    @GetMapping("/{id}")
    public Etudiant retrieveEtudiant(@PathVariable("id") long id) {
        return service.retrieveEtudiant(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeEtudiant(@PathVariable("id") long id) {
        service.removeEtudiant(id);
        return ResponseEntity.noContent().build();
    }
}
