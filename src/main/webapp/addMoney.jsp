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
<title>Add Money</title>

<link rel="stylesheet" href="style.css">
<link rel="stylesheet"
 href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>

<body>

<div class="form-box">
    <h2 style="text-align:center;">
        <i class="fa-solid fa-wallet"></i> Add Money
    </h2>

    <% if (request.getParameter("error") != null) { %>
        <p class="error">Failed to add money</p>
    <% } %>

    <form action="<%=request.getContextPath()%>/addMoney" method="post">

        <input type="number"
               name="amount"
               placeholder="Enter amount (Rs)"
               min="1"
               required>

        <button type="submit">
            <i class="fa-solid fa-plus"></i> Add to Wallet
        </button>
    </form>

</div>

</body>
</html>
