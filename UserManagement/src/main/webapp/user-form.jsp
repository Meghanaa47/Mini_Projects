<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>User Form</title>
    <style>
        body {
            background-color: #f0f0f0;
        }
        .container {
            width: 400px;
            margin: 50px auto;
            padding: 20px;
            background-color: white;
            border: 1px solid #ccc;
            border-radius: 8px;
        }
        label, input {
            display: block;
            width: 100%;
            margin-top: 10px;
        }
        input[type="text"] {
            padding: 8px;
        }
        button {
            margin-top: 20px;
            width: 100%;
            padding: 10px;
            background-color: #4CAF50;
            color: white;
            border: none;
            font-weight: bold;
        }
    </style>
</head>
<body>

<div class="container">
    <c:if test="${user != null}">
        <form action="update" method="post">
            <h2>Edit User</h2>
            <input type="hidden" name="id" value="${user.id}" />
    </c:if>
    <c:if test="${user == null}">
        <form action="insert" method="post">
            <h2>Add New User</h2>
    </c:if>

        <label>Name:</label>
        <input type="text" name="name" value="${user.name}" required />

        <label>Email:</label>
        <input type="text" name="email" value="${user.email}" required />

        <label>Country:</label>
        <input type="text" name="country" value="${user.country}" required />

        <button type="submit">Save</button>
    </form>
   
</div>

</body>
</html>
