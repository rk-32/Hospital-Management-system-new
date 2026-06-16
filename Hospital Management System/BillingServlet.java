package controller;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class BillingServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int consultation = Integer.parseInt(request.getParameter("consultation"));
        int lab = Integer.parseInt(request.getParameter("labTest"));
        int xray = Integer.parseInt(request.getParameter("xray"));

        int total = consultation + lab + xray;

        response.getWriter().println("Total Bill: £" + total);
    }
}