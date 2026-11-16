<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <title>Login - Personal Finance Tracker</title>

    <link rel="stylesheet"
          href="css/forms.css">

</head>

<body>

<div class="navbar">

    <h2>Personal Finance Tracker</h2>

</div>


<div class="container">

    <div class="form-card">

        <h1>Login</h1>

        <p>
            Login to manage your personal finances.
        </p>


        <%
            String error =
                    (String) request.getAttribute("error");

            if (error != null) {
        %>

            <div class="error">
                <%= error %>
            </div>

        <%
            }
        %>


        <form action="login" method="post">

            <div class="form-group">

                <label for="username">
                    Username
                </label>

                <input
                    type="text"
                    id="username"
                    name="username"
                    placeholder="Enter your username"
                    required>

            </div>


            <div class="form-group">

                <label for="password">
                    Password
                </label>

                <input
                    type="password"
                    id="password"
                    name="password"
                    placeholder="Enter your password"
                    required>

            </div>


            <button
                type="submit"
                class="btn">
                Login
            </button>

        </form>


        <div class="links">

            <p>
                Don't have an account?
                <a href="register.jsp">
                    Create an account
                </a>
            </p>

        </div>

    </div>

</div>

</body>
</html>
