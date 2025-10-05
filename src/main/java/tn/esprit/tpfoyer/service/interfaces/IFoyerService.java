package tn.esprit.tpfoyer.service.interfaces;

import tn.esprit.tpfoyer.entity.Foyer;
import java.util.List;

public interface IFoyerService {
    List<Foyer> retrieveAllFoyers();
    List<Foyer> addFoyers(List<Foyer> foyers);

    Foyer addFoyer(Foyer f);

    Foyer updateFoyer(Foyer f);
    Foyer retrieveFoyer(long idFoyer);
    void removeFoyer(long idFoyer);
}
