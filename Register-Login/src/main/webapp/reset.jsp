<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Reset password</title>
</head>
<body>
   <h3>Reset Password</h3>
   <form action="user" method="post">
    <input type="hidden" name="action" value="sendOtp">
    <label>Enter your registered email:</label><br>
    <input type="email" name="email" required><br><br>
    <button type="submit">Send OTP</button>
    </form>
    
    <form action="user" method="post">
    <input type="hidden" name="action" value="verifyOtp">
     <label>Enter OTP :</label><br>
    <input type="text" name="otp" required><br><br>
     <button type="submit">Verify</button>
     </form>
     
     
</body>
</html>