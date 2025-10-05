package tn.esprit.tpfoyer.service.interfaces;

import tn.esprit.tpfoyer.entity.Etudiant;
import java.util.List;

public interface IEtudiantService {
    List<Etudiant> retrieveAllEtudiants();
    List<Etudiant> addEtudiants(List<Etudiant> etudiants);
    Etudiant updateEtudiant(Etudiant e);
    Etudiant retrieveEtudiant(long idEtudiant); // ici: PK (souvent cin)
    void removeEtudiant(long idEtudiant);
}
