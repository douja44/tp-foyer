package tn.esprit.tpfoyer.entity;

import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Reservation {
    @Id
    private String idReservation;
    private LocalDate anneeUniversitaire;
    private Boolean estValide;

    @ManyToOne
    @JoinColumn(name = "id_chambre")
    private Chambre chambre;

    @ManyToMany(mappedBy = "reservations")
    private List<Etudiant> etudiants;

}
