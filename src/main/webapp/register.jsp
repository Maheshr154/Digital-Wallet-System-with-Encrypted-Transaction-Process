<!DOCTYPE html>
<html>
<head>
<title>Register | Secure Wallet</title>

<link rel="stylesheet" href="style.css">
<link rel="stylesheet"
 href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>

<body>

<div class="form-box">
    <h2 style="text-align:center;">
        <i class="fa-solid fa-user-plus"></i> Create Wallet
    </h2>

    <% if (request.getParameter("error") != null) { %>
        <p class="error">Registration failed. Try again.</p>
    <% } %>

    <form action="<%=request.getContextPath()%>/register" method="post">

        <input type="text" name="name"
               placeholder="Full Name" required>

        <input type="email" name="email"
               placeholder="Email address" required>

        <input type="password" name="password"
               placeholder="Create Password" required>

        <button type="submit">
            <i class="fa-solid fa-wallet"></i>
            Create Wallet
        </button>
    </form>

    <p style="text-align:center;margin-top:15px;">
        Already have an account?
        <a href="login.jsp" style="color:#5f259f;font-weight:600;">
            Login
        </a>
    </p>
</div>

</body>
</html>
