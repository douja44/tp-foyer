package tn.esprit.tpfoyer.entity;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "universite")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = "foyer")
public class Universite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUniversite;

    private String nomUniversite;
    private String adresse;

    @OneToOne(mappedBy = "universite")
    @JsonIgnore
    private Foyer foyer;
}
