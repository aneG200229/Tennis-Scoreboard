package entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "matches")
public class MatchEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "player1_id", nullable = false)
    private Player player1;
    @ManyToOne
    @JoinColumn(name = "player2_id", nullable = false)
    private Player player2;
    @ManyToOne
    @JoinColumn(nullable = false)
    private Player winner;
}
