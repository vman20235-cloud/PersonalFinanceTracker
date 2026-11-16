<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.User" %>
<%@ page import="model.Budget" %>
<%@ page import="model.Category" %>
<%@ page import="dao.BudgetDAO" %>
<%@ page import="dao.CategoryDAO" %>
<%@ page import="service.DataPath" %>
<%@ page import="java.util.List" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    CategoryDAO categoryDAO =
            new CategoryDAO(DataPath.getCategoriesFile());

    BudgetDAO budgetDAO =
            new BudgetDAO(DataPath.getBudgetsFile());

    List<Category> categories =
            categoryDAO.getCategoriesByUser(user.getUserId());

    List<Budget> budgets =
            budgetDAO.getBudgetsByUser(user.getUserId());

    String error =
            (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>
        Budget Management - Personal Finance Tracker
    </title>

    <link rel="stylesheet"
          href="css/budget.css">

</head>

<body>

<div class="navbar">

    <h2>Personal Finance Tracker</h2>

    <div>

        <a href="dashboard.jsp">
            Dashboard
        </a>

        <a href="transaction.jsp">
            Transactions
        </a>

        <a href="report.jsp">
            Reports
        </a>

        <a href="logout">
            Logout
        </a>

    </div>

</div>

<div class="container">

    <div class="welcome">

        <h1>
            Budget Management
        </h1>

        <p>
            Welcome,
            <strong><%= user.getUsername() %></strong>.
            Set and manage your monthly spending budgets.
        </p>

    </div>

    <div class="section">

        <h2>
            Set Monthly Budget
        </h2>

        <p>
            Create a budget for a specific category and month.
            If the same category and month already exists,
            the budget will be updated.
        </p>

        <%
            if (error != null) {
        %>

            <div class="error">
                <%= error %>
            </div>

        <%
            }
        %>

        <form action="budget" method="post">

            <div class="form-group">

                <label for="category">
                    Category
                </label>

                <select
                    id="category"
                    name="category"
                    required>

                    <option value="">
                        Select Category
                    </option>

                    <%
                        for (Category category : categories) {
                    %>

                        <option value="<%= category.getName() %>">
                            <%= category.getName() %>
                        </option>

                    <%
                        }
                    %>

                </select>

            </div>

            <div class="form-group">

                <label for="amount">
                    Budget Amount
                </label>

                <input
                    type="number"
                    id="amount"
                    name="amount"
                    placeholder="Enter budget amount"
                    step="0.01"
                    min="0.01"
                    required>

            </div>

            <div class="form-group">

                <label for="month">
                    Month
                </label>

                <input
                    type="month"
                    id="month"
                    name="month"
                    required>

            </div>

            <button
                type="submit"
                class="btn">

                Save Budget

            </button>

        </form>

    </div>

    <div class="section">

        <h2>
            Your Budgets
        </h2>

        <%
            if (budgets.isEmpty()) {
        %>

            <p class="empty">
                No budgets found.
                Create your first monthly budget above.
            </p>

        <%
            } else {
        %>

            <table>

                <tr>
                    <th>ID</th>
                    <th>Category</th>
                    <th>Budget Amount</th>
                    <th>Month</th>
                </tr>

                <%
                    for (Budget budget : budgets) {
                %>

                    <tr>

                        <td>
                            <%= budget.getBudgetId() %>
                        </td>

                        <td>
                            <%= budget.getCategory() %>
                        </td>

                        <td>
                            ₹<%= String.format(
                                    "%.2f",
                                    budget.getAmount()
                            ) %>
                        </td>

                        <td>
                            <%= budget.getMonth() %>
                        </td>

                    </tr>

                <%
                    }
                %>

            </table>

        <%
            }
        %>

    </div>

    <a href="dashboard.jsp"
       class="action-button">

        Back to Dashboard

    </a>

</div>

</body>
</html>