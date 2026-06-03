 package controller;

import java.io.IOException;

import dao.EmployeeDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeLoginServlet")
public class EmployeeLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        EmployeeDAO dao = new EmployeeDAO();

        boolean status = dao.validateEmployee(email, password);

        if(status) {
            response.sendRedirect("employeeDashboard.jsp");
        } else {
            response.getWriter().println("Invalid Login");
        }
    }
}