package service;

import entities.Player;
import exception.DuplicateNameException;
import exception.NotFoundException;
import model.Match;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;


public class OngoingMatchesService {
    private static final OngoingMatchesService INSTANCE = new OngoingMatchesService();
    private final Map<UUID, Match> ongoingMatches = new ConcurrentHashMap<>();

    private OngoingMatchesService() {

    }

    public UUID createMatch(Player playerOne, Player playerTwo) {
        validateDifferentPlayers(playerOne, playerTwo);
        UUID randomUuid = UUID.randomUUID();
        Match match = new Match(playerOne, playerTwo);
        ongoingMatches.put(randomUuid, match);
        return randomUuid;
    }

    public Match getMatch(UUID uuid) {
        Match match = ongoingMatches.get(uuid);
        if (match == null) {
            throw new NotFoundException("Match not found: " + uuid);
        }
        return match;
    }

    public void removeMatch(UUID uuid) {
        ongoingMatches.remove(uuid);
    }

    public static OngoingMatchesService getInstance() {
        return INSTANCE;
    }

    private void validateDifferentPlayers(Player playerOne, Player playerTwo) {
        String playerOneName = playerOne.getName();
        String playerTwoName = playerTwo.getName();
        if (playerOneName.equalsIgnoreCase(playerTwoName)) {
            throw new DuplicateNameException("Player names must be different");
        }
    }

}
