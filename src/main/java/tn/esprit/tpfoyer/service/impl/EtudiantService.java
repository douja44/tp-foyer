package tn.esprit.tpfoyer.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.tpfoyer.entity.Etudiant;
import tn.esprit.tpfoyer.repository.EtudiantRepository;
import tn.esprit.tpfoyer.service.interfaces.IEtudiantService;

import java.util.List;

@Service
@Transactional
public class EtudiantService implements IEtudiantService {

    private final EtudiantRepository repo;

    public EtudiantService(EtudiantRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Etudiant> retrieveAllEtudiants() {
        return repo.findAll();
    }

    @Override
    public List<Etudiant> addEtudiants(List<Etudiant> etudiants) {
        return repo.saveAll(etudiants);
    }

    @Override
    public Etudiant updateEtudiant(Etudiant e) {
        if (e == null || e.getCin() == null || !repo.existsById(e.getCin())) {
            throw new EntityNotFoundException("Etudiant introuvable pour mise à jour");
        }
        return repo.save(e);
    }

    @Override
    public Etudiant retrieveEtudiant(long idEtudiant) {
        return repo.findById(idEtudiant)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant introuvable"));
    }

    @Override
    public void removeEtudiant(long idEtudiant) {
        if (!repo.existsById(idEtudiant)) {
            throw new EntityNotFoundException("Etudiant introuvable pour suppression");
        }
        repo.deleteById(idEtudiant);
    }
}
