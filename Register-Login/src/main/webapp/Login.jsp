<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="model.User" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<style>
body{
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
}
  .container{
    width:400px;
    border:1px solid black;
    padding:30px;
    box-shadow:0 0 10px #ccc;
    border-radius:8px;
  }
  h1{
    text-align:center;
    
  }
  input{
    width:100%;
    height:30px;
    margin-bottom:10px;
  }
  button{
    width:100%;
    height:35px;
    background-color:#2b7de9;
    color:white;
    border:none;
    font-weight:bold;
    cursor:pointer;
  }
  button a{
  text-decoration:none;
  color:white;
  }
   .error {
            color: red;
            text-align: center;
        }
</style>
</head>
<body>
    <div class="container">
    <h1>Log in</h1>
           <% String error = request.getParameter("error"); %>
    <% if ("Notregister".equals(error)) { %>
        <p class="error">Email not registered. Please <a href="Register.jsp">Register</a>.</p>
    <% } else if ("1".equals(error)) { %>
        <p class="error">Invalid email or password.</p>
    <% } %>
    <form action="loginservlet" method="post">
    <label>Enter Email</label>
    <input type="email" name="email" required><br>
    <label>Enter Password</label>
    <input type="password" name="pass" required><br>
    <button type="submit">Login</button>
    </form>
    <p> Don't have an account? <a href="Register.jsp">Register now</a></p>
  </div>
   
</body>
</html>