package es.daw.pokemonleagueapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "pokemon")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "species", nullable = false, length = 50)
    private String species;

    @Column(name = "nickname", length = 50)
    private String nickname;

    @Column(name = "level", nullable = false)
    private Integer level;

    @Column(name = "capture_date", nullable = false)
    private LocalDate captureDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "trainer_id")
    private Trainer trainer;
}
