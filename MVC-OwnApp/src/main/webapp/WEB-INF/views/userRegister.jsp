<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html lang="en">
<head>
   
</head>
<body>
    
<form:form method ="POST" action="user/register">


FullName: <input type="text" name="fullname"><br>

email:<input type="text" name="email" ><br>

password:<input type="password" name="password" ><br>

contact:<input type="text" name="contact" ><br>



<input type="submit" name="Register">




</form:form>


</body>
</html>