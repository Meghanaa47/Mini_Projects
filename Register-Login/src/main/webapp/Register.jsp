<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Register</title>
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
   .error {
            color: red;
            text-align: center;
        }
   </style> 
</head>
<body>
    <div class="container">
   
    <form action="register" method="post">
        <h1>Register</h1>
               <% String error = request.getParameter("error"); %>
    <% if ("exist".equals(error)) { %>
        <p class="error">Email already registered. Please <a href="Login.jsp">Login</a>.</p>
    <% } else if ("insert_failed".equals(error)) { %>
        <p class="error">Something went wrong. Please try again.</p>
    <% } %>
        <label>Name:</label>
        <input type="text" name="name" required><br>
        <label>Reg No:</label>
        <input type="text" name="regno" required><br>
        <label>Branch:</label>
        <input type="text" name="branch" required><br>
        <label>Email:</label>
        <input type="email" name="email" required><br>
        <label>Password:</label>
        <input type="password" name="password" required><br>
        <button type="submit" value="Register">Register</button> 
        
        <p>Already have an account? <a href="Login.jsp">Login here</a></p>
    </form>
  </div>

</body>
</html>
