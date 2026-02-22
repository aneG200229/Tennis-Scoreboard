package model;


import entities.Player;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Match {
    private int playerOneSets;
    private int playerTwoSets;
    private final Player playerOne;
    private final Player playerTwo;
    private boolean finished;
    private Player winner;
    private SetScore currentSet;
    private final List<SetScore> completedSets;
    private static final int SETS_TO_WIN = 2;

    public Match(Player playerOne, Player playerTwo) {
        this.playerOneSets = 0;
        this.playerTwoSets = 0;
        this.finished = false;
        this.currentSet = new SetScore();
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.completedSets = new ArrayList<>();
    }

    public void pointWonBy(PlayerNumber scoringPlayer) {
        currentSet.pointWonBy(scoringPlayer);
        if (currentSet.isFinished()) {
            PlayerNumber setWinner = currentSet.getWinner();
            completedSets.add(currentSet);
            if (setWinner == PlayerNumber.PLAYER_ONE) {
                playerOneSets++;
            } else {
                playerTwoSets++;
            }

            if (playerOneSets == SETS_TO_WIN) {
                this.winner = playerOne;
                this.finished = true;
            } else if (playerTwoSets == SETS_TO_WIN) {
                this.winner = playerTwo;
                this.finished = true;
            } else {
                currentSet = new SetScore();
            }
        }


    }


}
