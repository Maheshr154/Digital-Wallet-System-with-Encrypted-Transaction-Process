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
<title>Wallet Dashboard</title>
<link rel="stylesheet" href="style.css">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>
<body>

<div class="nav">
     Hello, <%=user.getName()%>
</div>

<div class="card">
    <div>Wallet Balance</div>
    <div class="balance">Rs. ${balance}</div>
</div>

<div class="card actions">
    <a class="action-btn" href="addMoney.jsp">
        <i class="fa-solid fa-wallet"></i>Add Money
    </a>

    <a class="action-btn" href="sendMoney.jsp">
        <i class="fa-solid fa-paper-plane"></i>Send Money
    </a>

    <a class="action-btn" href="transactions">
        <i class="fa-solid fa-list"></i>Transactions
    </a>

    <a class="action-btn" href="login.jsp">
        <i class="fa-solid fa-right-from-bracket"></i>Logout
    </a>
</div>

</body>
</html>
