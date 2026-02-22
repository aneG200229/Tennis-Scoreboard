package model;

public class SetRules {
    private static final int GAMES_TO_WIN = 6;
    private static final int DIFFERENCE_GAMES_TO_WIN = 2;
    private static final int GAMES_FOR_TIEBREAK = 6;
    private static final int TIEBREAK_WINNER_GAMES = 7;
    private static final int TIEBREAK_LOSER_GAMES = 6;


    static boolean isSetFinished(int p1, int p2) {
        if ((p1 >= GAMES_TO_WIN || p2 >= GAMES_TO_WIN)
                && (p1 - p2 >= DIFFERENCE_GAMES_TO_WIN || p2 - p1 >= DIFFERENCE_GAMES_TO_WIN)) {
            return true;
        }

        if ((p1 == TIEBREAK_WINNER_GAMES && p2 == TIEBREAK_LOSER_GAMES)
                || (p2 == TIEBREAK_WINNER_GAMES && p1 == TIEBREAK_LOSER_GAMES)) {
            return true;
        }

        return false;
    }

    static PlayerNumber getSetWinner(int p1, int p2) {
        if (p1 > p2) {
            return PlayerNumber.PLAYER_ONE;
        }
        return PlayerNumber.PLAYER_TWO;

    }

    static AbstractGameScore nextGameRule(int p1, int p2) {
        if (p1 == GAMES_FOR_TIEBREAK && p2 == GAMES_FOR_TIEBREAK) {
            return new Tiebreak();
        } else {
            return new GameScore();
        }
    }


}
