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

    <meta charset="UTF-8">

    <title>Add Income - Personal Finance Tracker</title>

    <link rel="stylesheet"
          href="css/forms.css">

</head>

<body>

<div class="navbar">

    <h2>Personal Finance Tracker</h2>

    <div>
        <a href="dashboard.jsp">Dashboard</a>
        <a href="transaction.jsp">Transactions</a>
        <a href="logout">Logout</a>
    </div>

</div>


<div class="container">

    <div class="form-card">

        <h1>Add Income</h1>

        <p>
            Record a new source of income.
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
        <form action="income" method="post">

            <div class="form-group">

                <label for="source">
                    Income Source
                </label>

                <input
                    type="text"
                    id="source"
                    name="source"
                    placeholder="e.g. Salary, Freelance, Part Time Job"
                    required>

            </div>


            <div class="form-group">

                <label for="amount">
                    Amount
                </label>

                <input
                    type="number"
                    id="amount"
                    name="amount"
                    placeholder="Enter amount"
                    min="0.01"
                    step="0.01"
                    required>

            </div>


            <div class="form-group">

                <label for="date">
                    Date
                </label>

                <input
                    type="date"
                    id="date"
                    name="date"
                    required>

            </div>


            <button
                type="submit"
                class="btn">
                Add Income
            </button>

            <a
                href="dashboard.jsp"
                class="btn btn-secondary">
                Cancel
            </a>

        </form>

    </div>

</div>

</body>
</html>
