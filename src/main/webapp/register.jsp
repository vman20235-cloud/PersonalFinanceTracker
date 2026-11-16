<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <title>Register - Personal Finance Tracker</title>

    <link rel="stylesheet"
          href="css/forms.css">

</head>

<body>

<div class="navbar">

    <h2>Personal Finance Tracker</h2>

</div>


<div class="container">

    <div class="form-card">

        <h1>Create Account</h1>

        <p>
            Create an account to start managing your finances.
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


        <form action="register" method="post">

            <div class="form-group">

                <label for="username">
                    Username
                </label>

                <input
                    type="text"
                    id="username"
                    name="username"
                    placeholder="Choose a username"
                    required>

            </div>


            <div class="form-group">

                <label for="email">
                    Email
                </label>

                <input
                    type="email"
                    id="email"
                    name="email"
                    placeholder="Enter your email"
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
                    placeholder="Create a password"
                    required>

            </div>


            <button
                type="submit"
                class="btn">
                Create Account
            </button>

        </form>


        <div class="links">

            <p>
                Already have an account?
                <a href="login.jsp">
                    Login here
                </a>
            </p>

        </div>

    </div>

</div>

</body>
</html>
