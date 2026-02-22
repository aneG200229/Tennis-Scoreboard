package servlets;

import entities.Player;
import exception.DatabaseException;
import exception.DuplicateNameException;
import exception.ValidateException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import repository.PlayerRepository;
import service.OngoingMatchesService;
import util.Validator;

import java.io.IOException;
import java.util.UUID;

@WebServlet("/new-match")
public class NewMatchServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/new-match.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String playerOneName = req.getParameter("player1");
            Validator.validateName(playerOneName);
            String playerTwoName = req.getParameter("player2");
            Validator.validateName(playerTwoName);
            Player playerOne = PlayerRepository.getInstance().findOrCreate(playerOneName);
            Player playerTwo = PlayerRepository.getInstance().findOrCreate(playerTwoName);
            UUID uuidMatch = OngoingMatchesService.getInstance().createMatch(playerOne, playerTwo);
            resp.sendRedirect(req.getContextPath() + "/match-score?uuid=" + uuidMatch);
        } catch (ValidateException | DatabaseException | DuplicateNameException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/new-match.jsp").forward(req, resp);
        }


    }
}
