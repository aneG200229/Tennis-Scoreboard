import model.PointResult;
import model.Points;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class PointsTest {

    @Test
    void shouldMoveFromZeroToFifteenWhenWinningPoint(){
        Points firstPlayerPoint = Points.ZERO;
        Points secondPlayerPoint = Points.FORTY;

        PointResult result = firstPlayerPoint.onWin(secondPlayerPoint);

        assertEquals(Points.FIFTEEN, result.Point());
        assertFalse(result.gameFinished());
    }

    @Test
    void shouldMoveFromFortyToAdAtDeuce(){
        Points firstPlayerPoint = Points.FORTY;
        Points secondPlayerPoint = Points.FORTY;

        PointResult result = firstPlayerPoint.onWin(secondPlayerPoint);

        assertEquals(Points.AD, result.Point());
        assertFalse(result.gameFinished());
    }

    @Test
    void shouldWinAtAdWhenWinningPoint(){
        Points firstPlayerPoint = Points.AD;
        Points secondPlayerPoint = Points.FORTY;

        PointResult result = firstPlayerPoint.onWin(secondPlayerPoint);

        assertEquals(Points.AD,result.Point());
        assertTrue(result.gameFinished());
    }

    @Test
    void shouldDeuceWhenLosePoint(){
        Points firstPlayerPoint = Points.AD;

        Points points = firstPlayerPoint.onLose();

        assertEquals(Points.FORTY,points);
    }

    @Test
    void shouldWinWhenWinningPointAfterForty(){
        Points opponent = Points.THIRTY;
        Points winner = Points.FORTY;

        PointResult result = winner.onWin(opponent);

        assertEquals(Points.FORTY,result.Point());
        assertTrue(result.gameFinished());
    }

}
