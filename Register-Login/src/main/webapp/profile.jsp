<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="model.User" %>
    <% 
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("Login.jsp");
        return;
    }

    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Profile</title>
<style>
   body {
            font-family: Arial;
            padding: 50px;
        }
        .profile-box {
            width: 400px;
            margin: auto;
            border: 1px solid #ccc;
            padding: 20px;
            box-shadow: 0 0 10px #aaa;
            border-radius: 10px;
        }
        h2 {
            text-align: center;
        }
        p {
            font-size: 18px;
        }
        .logout {
            display: block;
            margin-top: 20px;
            text-align: center;
        }
</style>
</head>
<body>
    <div class="profile-box">
    <h2>Welcome <%= user.getName() %>!</h2>
    <p><strong>Reg No:</strong> <%= user.getRegno() %></p>
    <p><strong>Branch:</strong> <%= user.getBranch() %></p>
    <p><strong>Email:</strong> <%= user.getEmail() %></p>

    <div class="logout">
        <a href="Login.jsp">Logout</a>
    </div>
</div>
    
</body>
</html>