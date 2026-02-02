package servlet;

import dao.UserDAO;
import util.JWTUtil;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        PrintWriter out = resp.getWriter();
        resp.setContentType("application/json");

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        if (UserDAO.checkLogin(email, password)) {
            String token = JWTUtil.generateToken(email);
            out.print("{\"token\":\"" + token + "\"}");
        } else {
            out.print("{\"error\":\"Invalid Login\"}");
        }
    }
}
