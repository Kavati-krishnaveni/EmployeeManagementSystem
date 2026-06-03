package controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import dao.EmployeeDAO;
import model.Employee;

@WebServlet("/EmployeeRegisterServlet")
public class EmployeeRegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        Employee e = new Employee();

        e.setName(request.getParameter("name"));
        e.setEmail(request.getParameter("email"));
        e.setPassword(request.getParameter("password"));
        e.setDesignation(request.getParameter("designation"));
        e.setSalary(Double.parseDouble(request.getParameter("salary")));

        EmployeeDAO dao = new EmployeeDAO();

        if (dao.addEmployee(e)) {
            response.sendRedirect("employeeLogin.jsp");
        } else {
            response.getWriter().println("Registration Failed");
        }
    }
}