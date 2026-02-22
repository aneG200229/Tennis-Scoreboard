import entities.Player;
import model.Match;
import model.PlayerNumber;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MatchTest {
    private static final int POINTS_FOR_6_0_SET  = 24;


    @Test
    void shouldWinMatchAt2to0() {
        Player playerOne = new Player(1L,"Gosha");
        Player playerTwo = new Player(2L,"Misha");
        Match match = new Match(playerOne,playerTwo);

        winSet(match, PlayerNumber.PLAYER_ONE); //1-0
        winSet(match, PlayerNumber.PLAYER_ONE); //2-0

        assertTrue(match.isFinished());
        assertEquals(playerOne,match.getWinner());

    }

    @Test
    void shouldWinMatchAt2to1(){
        Player playerOne = new Player(1L,"Gosha");
        Player playerTwo = new Player(2L,"Misha");
        Match match = new Match(playerOne,playerTwo);

        winSet(match, PlayerNumber.PLAYER_ONE); //1-0
        winSet(match, PlayerNumber.PLAYER_TWO); //1-1
        winSet(match, PlayerNumber.PLAYER_TWO); //1-2


        assertTrue(match.isFinished());
        assertEquals(playerTwo,match.getWinner());

    }


    private void winSet(Match match, PlayerNumber player) {
        for (int i = 1; i <= POINTS_FOR_6_0_SET ; i++) {
            match.pointWonBy(player);
        }
    }

}
