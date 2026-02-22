package model;


import lombok.Getter;

@Getter
public class GameScore extends AbstractGameScore {
    private Points playerOnePoints;
    private Points playerTwoPoints;

    public GameScore() {
        this.playerOnePoints = Points.ZERO;
        this.playerTwoPoints = Points.ZERO;
    }

    @Override
    public void pointWonBy(PlayerNumber scoringPlayer) {
        if (scoringPlayer == PlayerNumber.PLAYER_ONE) {
            PointResult result = playerOnePoints.onWin(playerTwoPoints);
            playerOnePoints = result.Point();
            playerTwoPoints = playerTwoPoints.onLose();
            if (result.gameFinished()) {
                finished = true;
                winner = PlayerNumber.PLAYER_ONE;
            }

        } else {
            PointResult result = playerTwoPoints.onWin(playerOnePoints);
            playerTwoPoints = result.Point();
            playerOnePoints = playerOnePoints.onLose();
            if (result.gameFinished()) {
                finished = true;
                winner = PlayerNumber.PLAYER_TWO;
            }

        }
    }

    @Override
    public String getPlayerOnePointsDisplay() {
        return playerOnePoints.getDisplayValue();
    }

    @Override
    public String getPlayerTwoPointsDisplay() {
        return playerTwoPoints.getDisplayValue();
    }
}
