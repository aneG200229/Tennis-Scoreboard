package dto;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class MatchListDto {
    private String player1Name;
    private String player2Name;
    private String winner;
}
