package mapper;

import dto.FinishedMatchDto;
import dto.OngoingMatchDto;
import dto.SetResultDto;
import model.Match;

import java.util.UUID;
import java.util.stream.Collectors;

public class MatchScoreMapper {
    public static OngoingMatchDto toOnGoingDto(Match match, UUID uuid) {
        return OngoingMatchDto.builder().player1Name(match.getPlayerOne().getName())
                .player2Name(match.getPlayerTwo().getName())
                .player1Sets(match.getPlayerOneSets())
                .player2Sets(match.getPlayerTwoSets())
                .player1Games(match.getCurrentSet().getPlayerOneGames())
                .player2Games(match.getCurrentSet().getPlayerTwoGames())
                .player1Points(match.getCurrentSet().getCurrentGame().getPlayerOnePointsDisplay())
                .player2Points(match.getCurrentSet().getCurrentGame().getPlayerTwoPointsDisplay())
                .uuid(uuid.toString()).build();
    }

    public static FinishedMatchDto toFinishedDto(Match match) {
        return FinishedMatchDto.builder().player1Name(match.getPlayerOne().getName())
                .player2Name(match.getPlayerTwo().getName())
                .winner(match.getWinner().getName())
                .sets(match.getCompletedSets().stream()
                        .map(set -> new SetResultDto(set.getPlayerOneGames()
                                , set.getPlayerTwoGames())).collect(Collectors.toList())).build();
    }
}
