package controller;

import dao.UserDAO;
import model.User;
import service.DataPath;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username =
                request.getParameter("username");

        String email =
                request.getParameter("email");

        String password =
                request.getParameter("password");

        UserDAO userDAO =
                new UserDAO(DataPath.getUsersFile());

        User user =
                new User(
                        0,
                        username,
                        email,
                        password
                );

        boolean registered =
                userDAO.registerUser(user);

        if (registered) {

            response.sendRedirect("login.jsp");

        } else {

            request.setAttribute(
                    "error",
                    "Username or email already exists."
            );

            request.getRequestDispatcher(
                    "register.jsp"
            ).forward(request, response);
        }
    }
}
