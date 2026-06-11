<%@ page import="model.User" %>
<%
User user = (User) session.getAttribute("user");
if (user == null) {
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<title>Send Money</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<div class="form-box">
<h2>Send Money</h2>

<% if (request.getParameter("error") != null) { %>
    <p class="error">Transaction failed</p>
<% } %>

<form action="<%=request.getContextPath()%>/sendMoney" method="post">
    <input type="number" name="receiverId" placeholder="Receiver User ID" required>
    <input type="number" name="amount" placeholder="Amount" required>
    <button>Send Securely</button>
</form>
</div>

</body>
</html>
