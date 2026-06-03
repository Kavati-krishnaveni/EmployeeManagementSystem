package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.EmployeeDAO;
import model.Employee;

@WebServlet("/AddEmployeeServlet")
public class AddEmployeeServlet extends HttpServlet {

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

            response.setContentType("text/html");

            response.getWriter().println(
            	    "<html><body style='font-family:Arial;text-align:center;padding-top:100px;'>"
            	    + "<h2 style='color:green;'>✅ Employee Added Successfully!</h2>"
            	    + "<br><br>"
            	    + "<a href='addEmployee.jsp'>Add Another Employee</a>"
            	    + "<br><br>"
            	    + "<a href='viewEmployees.jsp'>View Employees</a>"
            	    + "</body></html>"
            	);

        } else {

            response.setContentType("text/html");

            response.getWriter().println(
                "<html><body style='font-family:Arial;text-align:center;padding-top:100px;'>"
                + "<h2 style='color:red;'>❌ Failed to Add Employee!</h2>"
                + "<br><br>"
                + "<a href='addEmployee.jsp'>Try Again</a>"
                + "</body></html>"
            );
        }
    }
}