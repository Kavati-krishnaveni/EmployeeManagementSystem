<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Employee</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Add Employee</h1>

<form action="AddEmployeeServlet" method="post">

    Name:
    <input type="text" name="name" required><br><br>

    Email:
    <input type="email" name="email" required><br><br>

    Password:
    <input type="password" name="password" required><br><br>

    designation:
    <input type="text" name="designation" required><br><br>

    Salary:
    <input type="number" name="salary" required><br><br>

    <input type="submit" value="Add Employee">

</form>

</body>
</html>