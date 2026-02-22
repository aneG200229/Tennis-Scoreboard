package dto;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class OngoingMatchDto {
    private String player1Name;
    private String player2Name;
    private int player1Sets;
    private int player2Sets;
    private int player1Games;
    private int player2Games;
    private String player1Points;
    private String player2Points;
    private String uuid;
}
