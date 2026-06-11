<%@ page import="java.util.*,model.Transaction,util.AESUtil,model.User" %>
<!DOCTYPE html>
<html>
<head>
<title>Transactions</title>
<link rel="stylesheet" href="style.css">
</head>
<body style="backgroundcolor:#3B153D7">

<h2 align="center" style="color:white;">Transaction History</h2>

<%
List<Transaction> list = (List<Transaction>) request.getAttribute("transactions");
User u = (User) session.getAttribute("user");
%>

<% if (list == null || list.isEmpty()) { %>
    <p class="msg">No transactions yet</p>
<% } else { %>

<table>
<tr>
<th>ID</th>
<th>Amount</th>
<th>Status</th>
<th>Date</th>
</tr>

<% for (Transaction t : list) {
    String amount = AESUtil.decrypt(t.getEncryptedAmount());
    boolean debit = t.getSenderId() == u.getId();
%>

<tr>
<td><%=t.getTransactionId()%></td>
<td class="<%=debit ? "debit" : "credit"%>">
    Rs <%=amount%>
</td>
<td><%=t.getStatus()%></td>
<td><%=t.getCreatedAt()%></td>
</tr>

<% } %>
</table>
<% } %>

</body>
</html>
