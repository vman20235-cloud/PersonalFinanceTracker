<%@ page import="model.User" %>
<%@ page import="model.Category" %>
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

    List<Category> categories =
            categoryDAO.getCategoriesByUser(user.getUserId());

    String error =
            (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>Category Management - Personal Finance Tracker</title>

    <link rel="stylesheet"
      href="css/categories.css">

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

        <h1>Category Management</h1>

        <p>
            Welcome,
            <strong><%= user.getUsername() %></strong>.
            Create and manage your expense categories.
        </p>

    </div>


    <!-- Add Category -->

    <div class="section">

        <h2>Add New Category</h2>

        <p>
            Create a category to organize your expenses.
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

        <form action="category" method="post">

            <div class="form-group">

                <label for="name">
                    Category Name
                </label>

                <input
                    type="text"
                    id="name"
                    name="name"
                    placeholder="e.g. Travel"
                    required>

            </div>

            <button
                type="submit"
                class="btn">

                Add Category

            </button>

        </form>

    </div>


    <!-- Existing Categories -->

    <div class="section">

        <h2>Your Categories</h2>

        <%
            if (categories.isEmpty()) {
        %>

            <p class="empty">
                No categories found.
                Add your first category above.
            </p>

        <%
            } else {
        %>

            <table>

                <tr>

                    <th>ID</th>

                    <th>Category Name</th>

                </tr>

                <%
                    for (Category category : categories) {
                %>

                    <tr>

                        <td>
                            <%= category.getCategoryId() %>
                        </td>

                        <td>
                            <%= category.getName() %>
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


    <a
        href="dashboard.jsp"
        class="action-button">

        Back to Dashboard

    </a>

</div>

</body>

</html>