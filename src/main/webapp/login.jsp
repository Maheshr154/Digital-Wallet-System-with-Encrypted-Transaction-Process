<!DOCTYPE html>
<html>
<head>
<title>Login | Secure Wallet</title>

<link rel="stylesheet" href="style.css">
<link rel="stylesheet"
 href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>

<body>

<div class="form-box">
    <h2 style="text-align:center;">
        <i class="fa-solid fa-lock"></i> Login
    </h2>

    <% if (request.getParameter("error") != null) { %>
        <p class="error">Invalid email or password</p>
    <% } %>

    <form action="<%=request.getContextPath()%>/login" method="post">

        <input type="email" name="email"
               placeholder="Email address" required>

        <input type="password" name="password"
               placeholder="Password" required>

        <button type="submit">
            <i class="fa-solid fa-arrow-right-to-bracket"></i>
            Login
        </button>
    </form>

    <p style="text-align:center;margin-top:15px;">
        New user?
        <a href="register.jsp" style="color:#5f259f;font-weight:600;">
            Create Wallet
        </a>
    </p>
</div>

</body>
</html>
