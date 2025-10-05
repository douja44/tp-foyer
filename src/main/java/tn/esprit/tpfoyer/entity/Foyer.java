package tn.esprit.tpfoyer.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.ArrayList;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Foyer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFoyer;
    private String nomFoyer;
    private Long capaciteFoyer;


    @OneToOne
    @JoinColumn(name = "id_universite")
    private Universite universite;

    @OneToMany(mappedBy = "foyer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Bloc> blocs = new ArrayList<>();

    List<Foyer> retrieveAllFoyers() {
        return null;
    }

    Foyer addFoyer(Foyer f) {
        return null;
    }

    Foyer updateFoyer(Foyer f) {
        return null;
    }

    Foyer retrieveFoyer(long idFoyer) {
        return null;
    }

    void removeFoyer(long idFoyer) {

    }

}
