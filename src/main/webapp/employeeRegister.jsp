
<html>
<head>
<meta charset="UTF-8">
<title>Employee Register</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="form-container">
<h2>Employee Registration</h2>

<form action="EmployeeRegisterServlet" method="post">

<input type="text" name="name" placeholder="Enter Name">
<input type="email" name="email" placeholder="Enter Email">
<input type="password" name="password" placeholder="Enter Password">
<input type="text" name="designation" placeholder="Designation">
<input type="text" name="salary" placeholder="Salary">

<button type="submit">Register</button>

</form>

</div>

</body>
</html>