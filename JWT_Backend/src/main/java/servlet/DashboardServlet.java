package servlet;

import util.JWTUtil;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class DashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        PrintWriter out = resp.getWriter();
        resp.setContentType("application/json");

        String auth = req.getHeader("Authorization");
        if (auth == null) {
            out.print("{\"error\":\"No Token\"}");
            return;
        }

        String token = auth.split(" ")[1];

        try {
            String user = JWTUtil.verifyToken(token);
            out.print("{\"message\":\"Welcome " + user + "\"}");
        } catch (Exception e) {
            out.print("{\"error\":\"Invalid Token\"}");
        }
    }
}
