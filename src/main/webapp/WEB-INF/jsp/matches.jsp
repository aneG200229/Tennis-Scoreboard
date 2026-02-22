<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tennis Scoreboard | Finished Matches</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

    <script src="${pageContext.request.contextPath}/js/app.js"></script>
</head>

<body>
<header class="header">
    <section class="nav-header">
        <div class="brand">
            <div class="nav-toggle">
                <img src="${pageContext.request.contextPath}/images/menu.png" alt="Logo" class="logo">
            </div>
            <span class="logo-text">TennisScoreboard</span>
        </div>
        <div>
            <nav class="nav-links">
                <a class="nav-link" href="${pageContext.request.contextPath}/">Home</a>
                <a class="nav-link" href="${pageContext.request.contextPath}/matches">Matches</a>
            </nav>
        </div>
    </section>
</header>
<main>
    <div class="container">
        <h1>Matches</h1>
        <form method="get" action="${pageContext.request.contextPath}/matches">
            <div class="input-container">
                <input class="input-filter" placeholder="Filter by name" type="text" name="filter_by_player_name" value="${dto.filter}"/>
                <input type="hidden" name = "page" value="1">
                <div>
                    <a href="${pageContext.request.contextPath}/matches">
                        <button class="btn-filter">Reset Filter</button>
                    </a>
                </div>
            </div>
        </form>

        <table class="table-matches">
            <tr>
                <th>Player One</th>
                <th>Player Two</th>
                <th>Winner</th>
            </tr>
            <c:if test="${empty dto.matches}">
                <tr>
                    <td colspan="3">No matches found</td>
                </tr>
            </c:if>

            <c:forEach var="match" items="${dto.matches}">
                <tr>
                    <td>${match.player1Name}</td>
                    <td>${match.player2Name}</td>
                    <td>${match.winner}</td>
                </tr>
            </c:forEach>
        </table>

        <div class="pagination">
            <c:if test="${dto.hasPrevious}">
                <a class="prev" href="?page=${dto.currentPage - 1}&filter_by_player_name=${dto.filter}"> < </a>
            </c:if>
            <c:if test="${!dto.hasPrevious}">
                <span class="prev disabled"> < </span>
            </c:if>
            <c:forEach begin="1" end="${dto.totalPages}" var="pageNum">
                <c:choose>
                    <c:when test="${pageNum == dto.currentPage}">
                        <span class="num-page current">${pageNum}</span>
                    </c:when>
                    <c:otherwise>
                        <a class="num-page" href="?page=${pageNum}&filter_by_player_name=${dto.filter}">${pageNum}</a>
                    </c:otherwise>
                </c:choose>
            </c:forEach>
            <c:if test="${dto.hasNext}">
                <a class="next" href="?page=${dto.currentPage + 1}&filter_by_player_name=${dto.filter}"> > </a>
            </c:if>
            <c:if test="${!dto.hasNext}">
                <span class="next disabled"> > </span>
            </c:if>
        </div>
    </div>
</main>
<footer>
    <div class="footer">
        <p>&copy; Tennis Scoreboard, project from <a href="https://zhukovsd.github.io/java-backend-learning-course/">zhukovsd/java-backend-learning-course</a>
            roadmap.</p>
    </div>
</footer>
</body>
</html>
