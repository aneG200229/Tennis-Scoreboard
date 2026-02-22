package model;


import lombok.Getter;

@Getter
public class SetScore {
    private int playerOneGames;
    private int playerTwoGames;
    private AbstractGameScore currentGame;
    private PlayerNumber winner;
    private boolean finished;


    public SetScore() {
        this.playerOneGames = 0;
        this.playerTwoGames = 0;
        this.currentGame = new GameScore();
        this.finished = false;
    }

    public void pointWonBy(PlayerNumber scoringPlayer) {
        currentGame.pointWonBy(scoringPlayer);
        if (currentGame.isFinished()) {
            PlayerNumber gameWinner = currentGame.getWinner();
            if (gameWinner == PlayerNumber.PLAYER_ONE) {
                playerOneGames++;
            } else {
                playerTwoGames++;
            }


            if (SetRules.isSetFinished(playerOneGames, playerTwoGames)) {
                finished = true;
                winner = SetRules.getSetWinner(playerOneGames, playerTwoGames);
            } else {
                currentGame = SetRules.nextGameRule(playerOneGames, playerTwoGames);
            }

        }

    }


}
