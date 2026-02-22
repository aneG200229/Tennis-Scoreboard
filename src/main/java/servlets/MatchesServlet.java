package servlets;

import dto.PageDto;
import exception.DatabaseException;
import exception.ValidateException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.MatchesHistoryService;
import util.Validator;

import java.io.IOException;

@WebServlet("/matches")
public class MatchesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String pageStr = req.getParameter("page");
            if (pageStr == null || pageStr.isBlank()) {
                pageStr = "1";
            }
            String filterName = req.getParameter("filter_by_player_name");
            Integer page = Validator.validatePage(pageStr);
            PageDto dto = MatchesHistoryService.getInstance().getMatches(page, filterName);
            req.setAttribute("dto", dto);
            req.getRequestDispatcher("/WEB-INF/jsp/matches.jsp").forward(req, resp);
        } catch (ValidateException | DatabaseException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/index.jsp").forward(req, resp);
        }
    }
}
