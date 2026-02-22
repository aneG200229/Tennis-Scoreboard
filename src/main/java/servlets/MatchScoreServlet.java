package servlets;

import dto.FinishedMatchDto;
import dto.OngoingMatchDto;
import entities.MatchEntity;
import exception.NotFoundException;
import exception.ValidateException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mapper.MatchScoreMapper;
import model.Match;
import model.PlayerNumber;
import repository.MatchRepository;
import service.OngoingMatchesService;
import util.Validator;

import java.io.IOException;
import java.util.UUID;

@WebServlet("/match-score")
public class MatchScoreServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String uuidStr = req.getParameter("uuid");
            UUID uuid = Validator.validateUuid(uuidStr);
            Match match = OngoingMatchesService.getInstance().getMatch(uuid);
            OngoingMatchDto matchDto = MatchScoreMapper.toOnGoingDto(match, uuid);
            req.setAttribute("dto", matchDto);
            req.setAttribute("uuid", uuid);
            req.getRequestDispatcher("/WEB-INF/jsp/match-score.jsp").forward(req, resp);
        } catch (ValidateException | NotFoundException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/index.jsp").forward(req, resp);
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            PlayerNumber playerNumber = PlayerNumber.valueOf(req.getParameter("player"));
            String uuidStr = req.getParameter("uuid");
            UUID uuid = Validator.validateUuid(uuidStr);
            Match match = OngoingMatchesService.getInstance().getMatch(uuid);
            req.setAttribute("uuid", uuid);
            match.pointWonBy(playerNumber);
            if (match.isFinished()) {
                FinishedMatchDto finishedDto = MatchScoreMapper.toFinishedDto(match);
                MatchEntity entity = MatchEntity.builder().player1(match.getPlayerOne())
                        .player2(match.getPlayerTwo())
                        .winner(match.getWinner()).build();
                MatchRepository.getInstance().save(entity);
                OngoingMatchesService.getInstance().removeMatch(uuid);
                req.setAttribute("dto", finishedDto);
                req.getRequestDispatcher("/WEB-INF/jsp/match-finished.jsp").forward(req, resp);
            } else {
                OngoingMatchDto ongoingDto = MatchScoreMapper.toOnGoingDto(match, uuid);
                req.setAttribute("dto", ongoingDto);
                req.getRequestDispatcher("/WEB-INF/jsp/match-score.jsp").forward(req, resp);
            }

        } catch (ValidateException | NotFoundException | IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/index.jsp").forward(req, resp);
        }

    }
}
