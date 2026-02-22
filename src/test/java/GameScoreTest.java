import model.GameScore;
import model.PlayerNumber;
import model.Points;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameScoreTest {

    @Test
    void shouldFinishGameWhenPlayerOneWin() {
        GameScore game = new GameScore();

        winPoints(game, PlayerNumber.PLAYER_ONE, 4);

        assertTrue(game.isFinished());
        assertEquals(PlayerNumber.PLAYER_ONE, game.getWinner());

    }

    @Test
    void shouldFinishGameWhenPlayerTwoWinAfterDeuce() {
        GameScore game = new GameScore();

        winPoints(game, PlayerNumber.PLAYER_ONE, 3);
        winPoints(game,PlayerNumber.PLAYER_TWO,5);


        assertTrue(game.isFinished());
        assertEquals(PlayerNumber.PLAYER_TWO, game.getWinner());
    }

    @Test
    void shouldDeuceAfterPlayerOneWonPoint() {
        GameScore game = new GameScore();

        winPoints(game, PlayerNumber.PLAYER_ONE, 3);
        winPoints(game, PlayerNumber.PLAYER_TWO, 3);
        game.pointWonBy(PlayerNumber.PLAYER_TWO);
        game.pointWonBy(PlayerNumber.PLAYER_ONE);

        assertFalse(game.isFinished());
        assertEquals(Points.FORTY,game.getPlayerOnePoints());
        assertEquals(Points.FORTY,game.getPlayerTwoPoints());
    }

    private void winPoints(GameScore game, PlayerNumber player, int pointsCount) {
        for (int i = 1; i <= pointsCount; i++) {
            game.pointWonBy(player);
        }
    }
}
