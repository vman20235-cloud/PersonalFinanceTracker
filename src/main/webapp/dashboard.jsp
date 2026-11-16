<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.User" %>
<%@ page import="model.Income" %>
<%@ page import="model.Expense" %>
<%@ page import="dao.IncomeDAO" %>
<%@ page import="dao.ExpenseDAO" %>
<%@ page import="service.DataPath" %>
<%@ page import="java.util.List" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    IncomeDAO incomeDAO =
            new IncomeDAO(DataPath.getIncomesFile());

    ExpenseDAO expenseDAO =
            new ExpenseDAO(DataPath.getExpensesFile());

    List<Income> incomes =
            incomeDAO.getIncomesByUser(user.getUserId());

    List<Expense> expenses =
            expenseDAO.getExpensesByUser(user.getUserId());

    double totalIncome = 0;
    double totalExpenses = 0;

    for (Income income : incomes) {
        totalIncome += income.getAmount();
    }

    for (Expense expense : expenses) {
        totalExpenses += expense.getAmount();
    }

    double balance = totalIncome - totalExpenses;
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Personal Finance Tracker</title>
    <link rel="stylesheet" href="css/dashboard.css">
</head>

<body>

<div class="navbar">
    <h2>Personal Finance Tracker</h2>

    <div>
        <a href="dashboard.jsp">Dashboard</a>
        <a href="transaction.jsp">Transactions</a>
        <a href="report.jsp">Reports</a>
        <a href="logout">Logout</a>
    </div>
</div>

<div class="container">

    <div class="welcome">
        <h1>
            Welcome, <%= user.getUsername() %>
        </h1>

        <p>
            Manage and monitor your personal finances.
        </p>
    </div>

    <!-- Financial Summary -->
    <div class="cards">

        <div class="card">
            <h3>Total Income</h3>

            <div class="amount">
                ₹<%= String.format("%.2f", totalIncome) %>
            </div>
        </div>

        <div class="card">
            <h3>Total Expenses</h3>

            <div class="amount">
                ₹<%= String.format("%.2f", totalExpenses) %>
            </div>
        </div>

        <div class="card">
            <h3>Current Balance</h3>

            <div class="amount">
                ₹<%= String.format("%.2f", balance) %>
            </div>
        </div>

    </div>

    <!-- Quick Actions -->
    <div class="section">

        <h2>Quick Actions</h2>

        <div class="actions">

            <a class="action-button"
               href="income.jsp">
                Add Income
            </a>

            <a class="action-button"
               href="expense.jsp">
                Add Expense
            </a>

            <a class="action-button"
               href="categories.jsp">
                Categories
            </a>

            <a class="action-button"
               href="budget.jsp">
                Manage Budget
            </a>

            <a class="action-button"
               href="transaction.jsp">
                Transactions
            </a>

            <a class="action-button"
               href="report.jsp">
                Financial Reports
            </a>

        </div>
    </div>

    <!-- Recent Income -->
    <div class="section">

        <h2>Recent Income</h2>

        <%
            if (incomes.isEmpty()) {
        %>

            <p class="empty">
                No income records available.
            </p>

        <%
            } else {
        %>

        <table>

            <tr>
                <th>Source</th>
                <th>Amount</th>
                <th>Date</th>
            </tr>

            <%
                for (Income income : incomes) {
            %>

            <tr>

                <td>
                    <%= income.getSource() %>
                </td>

                <td>
                    ₹<%= String.format(
                            "%.2f",
                            income.getAmount()
                    ) %>
                </td>

                <td>
                    <%= income.getDate() %>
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

    <!-- Recent Expenses -->
    <div class="section">

        <h2>Recent Expenses</h2>

        <%
            if (expenses.isEmpty()) {
        %>

            <p class="empty">
                No expense records available.
            </p>

        <%
            } else {
        %>

        <table>

            <tr>
                <th>Category</th>
                <th>Description</th>
                <th>Amount</th>
                <th>Date</th>
            </tr>

            <%
                for (Expense expense : expenses) {
            %>

            <tr>

                <td>
                    <%= expense.getCategory() %>
                </td>

                <td>
                    <%= expense.getDescription() %>
                </td>

                <td>
                    ₹<%= String.format(
                            "%.2f",
                            expense.getAmount()
                    ) %>
                </td>

                <td>
                    <%= expense.getDate() %>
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

</div>

</body>
</html>