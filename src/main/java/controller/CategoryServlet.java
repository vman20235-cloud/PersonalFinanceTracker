package controller;

import dao.CategoryDAO;
import model.Category;
import model.User;
import service.DataPath;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/category")
public class CategoryServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User user =
                (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String name =
                request.getParameter("name");

        if (name == null || name.trim().isEmpty()) {
            response.sendRedirect("categories.jsp");
            return;
        }

        CategoryDAO categoryDAO =
                new CategoryDAO(
                        DataPath.getCategoriesFile()
                );

        Category category =
                new Category(
                        0,
                        user.getUserId(),
                        name.trim()
                );

        boolean added =
                categoryDAO.addCategory(category);

        if (added) {

            response.sendRedirect("categories.jsp");

        } else {

            request.setAttribute(
                    "error",
                    "Category already exists."
            );

            request.getRequestDispatcher(
                    "categories.jsp"
            ).forward(request, response);
        }
    }
}
