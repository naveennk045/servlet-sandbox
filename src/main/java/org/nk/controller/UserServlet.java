package org.nk.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.nk.model.User;
import org.nk.service.UserService;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private UserService userService;
    private ObjectMapper mapper;

    public UserServlet() {
        this.userService = new UserService();
        this.mapper = new ObjectMapper();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");

        resp.setContentType("application/json");

        try {

            List<User> users = userService.getUser(email);

            String json = mapper.writeValueAsString(users);


            resp.getWriter().write(json);

        } catch (Exception e) {

            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            resp.getWriter().write("{\"error\":\"Server Error\" }");
            resp.getWriter().write(e.getMessage());
        }
    }
}