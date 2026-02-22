package dto;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
@Getter
public class FinishedMatchDto {
    private String player1Name;
    private String player2Name;
    private String winner;
    private List<SetResultDto> sets;
}
