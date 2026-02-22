package model;

public class Tiebreak extends AbstractGameScore {
    private int playerOnePoints;
    private int playerTwoPoints;
    private static final int POINTS_TO_WIN_TIEBREAK = 7;
    private static final int POINTS_DIFFERENCE = 2;

    @Override
    public void pointWonBy(PlayerNumber scoringPlayer) {
        if (scoringPlayer == PlayerNumber.PLAYER_ONE) {
            playerOnePoints++;
            if (playerOnePoints >= POINTS_TO_WIN_TIEBREAK && playerOnePoints - playerTwoPoints >= POINTS_DIFFERENCE) {
                finished = true;
                winner = PlayerNumber.PLAYER_ONE;
            }
        } else {
            playerTwoPoints++;
            if (playerTwoPoints >= POINTS_TO_WIN_TIEBREAK && playerTwoPoints - playerOnePoints >= POINTS_DIFFERENCE) {
                finished = true;
                winner = PlayerNumber.PLAYER_TWO;
            }
        }
    }

    @Override
    public String getPlayerOnePointsDisplay() {
        return String.valueOf(playerOnePoints);
    }

    @Override
    public String getPlayerTwoPointsDisplay() {
        return String.valueOf(playerTwoPoints);
    }
}
