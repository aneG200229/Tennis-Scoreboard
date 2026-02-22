import model.PlayerNumber;
import model.SetScore;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SetScoreTest {

    @Test
    void shouldFinishSetWhenPlayerOneWin() {
        SetScore set = new SetScore();

        winGames(set, PlayerNumber.PLAYER_ONE, 6);


        assertTrue(set.isFinished());
        assertEquals(PlayerNumber.PLAYER_ONE, set.getWinner());
    }

    @Test
    void shouldFinishSetWhenPlayerOneWins6to4() {
        SetScore set = new SetScore();

        winGames(set,PlayerNumber.PLAYER_ONE,4); //4-0
        winGames(set,PlayerNumber.PLAYER_TWO,4); //4-4
        winGame(set,PlayerNumber.PLAYER_ONE); //5-4
        winGame(set,PlayerNumber.PLAYER_ONE); //6-4


        assertTrue(set.isFinished());
        assertEquals(PlayerNumber.PLAYER_ONE, set.getWinner());
    }

    @Test
    void shouldNotFinishSetAt6to5() {
        SetScore set = new SetScore();

        winGames(set,PlayerNumber.PLAYER_ONE,4); //4-0
        winGames(set,PlayerNumber.PLAYER_TWO,4); //4-4
        winGame(set,PlayerNumber.PLAYER_ONE); //5-4
        winGame(set,PlayerNumber.PLAYER_TWO); //5-5
        winGame(set,PlayerNumber.PLAYER_ONE); //6-5

        assertFalse(set.isFinished());
    }

    @Test
    void shouldFinishSetAt7to5(){
        SetScore set = new SetScore();

        winGames(set,PlayerNumber.PLAYER_ONE,4); //4-0
        winGames(set,PlayerNumber.PLAYER_TWO,4); //4-4
        winGame(set,PlayerNumber.PLAYER_ONE); //5-4
        winGame(set,PlayerNumber.PLAYER_TWO); //5-5
        winGame(set,PlayerNumber.PLAYER_ONE); //6-5
        winGame(set,PlayerNumber.PLAYER_ONE); //7-5

        assertTrue(set.isFinished());
        assertEquals(PlayerNumber.PLAYER_ONE, set.getWinner());

    }

    @Test
    void shouldNotFinishSetAtSixSix() {
        SetScore set = new SetScore();

        winGames(set,PlayerNumber.PLAYER_ONE,5);
        winGames(set,PlayerNumber.PLAYER_TWO,5);
        winGame(set,PlayerNumber.PLAYER_ONE);
        winGame(set,PlayerNumber.PLAYER_TWO);

        assertFalse(set.isFinished());
    }

    @Test
    void shouldWinSetAfterTiebreak() {
        SetScore set = new SetScore();

        winGames(set,PlayerNumber.PLAYER_ONE,5);
        winGames(set,PlayerNumber.PLAYER_TWO,5);
        winGame(set,PlayerNumber.PLAYER_ONE);
        winGame(set,PlayerNumber.PLAYER_TWO);

        winTiebreak(set, PlayerNumber.PLAYER_ONE);

        assertTrue(set.isFinished());
        assertEquals(PlayerNumber.PLAYER_ONE, set.getWinner());
        assertEquals(7, set.getPlayerOneGames());
        assertEquals(6, set.getPlayerTwoGames());
    }

    @Test
    void shouldLoseSetAfterTiebreak() {
        SetScore set = new SetScore();

        winGames(set,PlayerNumber.PLAYER_ONE,5);
        winGames(set,PlayerNumber.PLAYER_TWO,5);
        winGame(set,PlayerNumber.PLAYER_ONE);
        winGame(set,PlayerNumber.PLAYER_TWO);

        winTiebreak(set, PlayerNumber.PLAYER_TWO);

        assertTrue(set.isFinished());
        assertEquals(PlayerNumber.PLAYER_TWO, set.getWinner());
    }




    private void winGames(SetScore set, PlayerNumber player, int gamesCount) {
        for (int i = 1; i <= gamesCount; i++) {
            winGame(set, player);
        }
    }

    private void winGame(SetScore set, PlayerNumber player) {
        set.pointWonBy(player);
        set.pointWonBy(player);
        set.pointWonBy(player);
        set.pointWonBy(player);
    }

    private void winTiebreak(SetScore set, PlayerNumber player) {
        for (int i = 0; i < 7; i++) {
            set.pointWonBy(player);
        }
    }
}
