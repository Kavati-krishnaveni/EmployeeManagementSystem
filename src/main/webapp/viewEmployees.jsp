<%@ page import="java.util.*,model.Employee,dao.EmployeeDAO" %>

<html>
<head>
<title>View Employees</title>

<style>
body{
    font-family: Arial, sans-serif;
    background:#f4f4f4;
    text-align:center;
}

h2{
    color:#333;
}

table{
    width:80%;
    margin:auto;
    border-collapse:collapse;
    background:white;
}

th,td{
    border:1px solid #ddd;
    padding:10px;
}

th{
    background:#4CAF50;
    color:white;
}

tr:nth-child(even){
    background:#f2f2f2;
}

a{
    text-decoration:none;
    color:red;
}
</style>

</head>
<body>

<h2>Employee List</h2>

<%
EmployeeDAO dao = new EmployeeDAO();
List<Employee> list = dao.getAllEmployees();
%>

<table>

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Designation</th>
    <th>Salary</th>
    <th>Action</th>
</tr>

<%
for(Employee e : list){
%>

<tr>
    <td><%= e.getId() %></td>
    <td><%= e.getName() %></td>
    <td><%= e.getEmail() %></td>
    <td><%= e.getDesignation() %></td>
    <td><%= e.getSalary() %></td>

    <td>
        <a href="DeleteEmployeeServlet?id=<%= e.getId() %>">
            Delete
        </a>
    </td>
</tr>

<%
}
%>

</table>

<br><br>

<a href="adminDashboard.jsp">Back to Dashboard</a>

</body>
</html>