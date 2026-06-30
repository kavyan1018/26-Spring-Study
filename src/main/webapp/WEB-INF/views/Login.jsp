<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family: Arial, sans-serif;
}

body{
    background: linear-gradient(135deg, #667eea, #764ba2);
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
}

.container{
    background:white;
    padding:30px;
    border-radius:15px;
    width:400px;
    box-shadow:0 10px 25px rgba(0,0,0,0.2);
}

h2{
    text-align:center;
    margin-bottom:25px;
    color:#333;
}

.form-group{
    margin-bottom:18px;
}

label{
    display:block;
    margin-bottom:5px;
    font-weight:bold;
    color:#555;
}

input[type="text"],
input[type="password"]{
    width:100%;
    padding:10px;
    border:1px solid #ccc;
    border-radius:8px;
    outline:none;
}

input[type="text"]:focus,
input[type="password"]:focus{
    border-color:#667eea;
}

input[type="submit"]{
    width:100%;
    padding:12px;
    background:#667eea;
    color:white;
    border:none;
    border-radius:8px;
    font-size:16px;
    cursor:pointer;
    transition:0.3s;
}

input[type="submit"]:hover{
    background:#5563d6;
}

.signup-link{
    display:block;
    text-align:center;
    margin-top:15px;
    text-decoration:none;
    color:#667eea;
    font-weight:bold;
}

.signup-link:hover{
    text-decoration:underline;
}
</style>

</head>
<body>

<div class="container">


<h2>Login</h2>

<form action="authenticateUser" method="post">

    <div class="form-group">
        <label>Email</label>
        <input type="text" name="email">
    </div>

    <div class="form-group">
        <label>Password</label>
        <input type="password" name="password">
    </div>

    <input type="submit" value="Login">

</form>

<a href="signup" class="signup-link">
    Don't have an account? Signup
</a>


</div>

</body>
</html>
