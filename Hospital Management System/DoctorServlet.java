package controller;

import dao.DoctorDAO;
import model.Doctor;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class DoctorServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action.equals("add")) {

            Doctor doctor = new Doctor(
                    request.getParameter("fullName"),
                    request.getParameter("dob"),
                    request.getParameter("phone"),
                    request.getParameter("email"),
                    request.getParameter("role"),
                    request.getParameter("specialty")
            );

            DoctorDAO.addDoctor(doctor);
            response.sendRedirect("doctor-management.html");
        }
    }
}