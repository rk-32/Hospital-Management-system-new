package controller;

import dao.TeamDAO;
import model.Team;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class TeamServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String specialty = request.getParameter("specialty");
        int consultantId = Integer.parseInt(request.getParameter("consultantId"));

        Team team = new Team(specialty, consultantId);
        TeamDAO.createTeam(team);

        response.sendRedirect("team-management.html");
    }
}