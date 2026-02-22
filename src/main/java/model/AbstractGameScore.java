package model;

import lombok.Getter;

public abstract class AbstractGameScore {
    @Getter
    protected boolean finished;
    @Getter
    protected PlayerNumber winner;

    public abstract void pointWonBy(PlayerNumber scoringPlayer);

    public abstract String getPlayerOnePointsDisplay();

    public abstract String getPlayerTwoPointsDisplay();

}
