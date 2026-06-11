<%@ page import="model.User" %>
<%
User admin=(User)session.getAttribute("user");
if(admin==null || !"ADMIN".equals(admin.getRole())){
response.sendRedirect("login.jsp");return;}
%>
<!DOCTYPE html>
<html>
<head>
<title>Admin Panel</title>
<style>
body{font-family:Arial;background:#eef2f7;}
.box{margin:50px;padding:30px;background:#fff;border-radius:10px;}
</style>
</head>
<body>

<div class="box">
<h2>Admin Dashboard</h2>
<p>Monitor users and transactions</p>
</div>

</body>
</html>
