package tn.esprit.tpfoyer.entity;



import java.util.List;
import java.time.LocalDate;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEtudiant;
    private String nomEt;
    private String prenomEt;
    private Long cin;
    private String ecole;
    private LocalDate dateNaissance;

    @ManyToMany
    @JoinTable(
            name = "etudiant_reservation",
            joinColumns = @JoinColumn(name = "cin_etudiant", referencedColumnName = "cin"),
            inverseJoinColumns = @JoinColumn(name = "id_reservation", referencedColumnName = "idReservation")
    )
    private List<Reservation> reservations;


}
