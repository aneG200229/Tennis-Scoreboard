package mapper;

import dto.MatchListDto;
import entities.MatchEntity;

public class MatchMapper {
    public static MatchListDto toMatchListDto(MatchEntity entity) {
        return MatchListDto.builder().player1Name(entity.getPlayer1().getName())
                .player2Name(entity.getPlayer2().getName()).winner(entity.getWinner().getName())
                .build();
    }
}
