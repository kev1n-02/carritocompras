package controllers;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import services.LoginServiceSessionImpl;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;

@WebServlet({"/login", "/login.html"})
public class LoginServlet extends HttpServlet {
    final static String USERNAME = "admin";
    final static String PASSWORD = "123";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws jakarta.servlet.ServletException, java.io.IOException {
       LoginServiceSessionImpl auth = new LoginServiceSessionImpl();
       Optional<String> usernameOptional = auth.getUsername(req);

       if(usernameOptional.isPresent()){
           resp.setContentType("text/html;charset=UTF-8");
           try (PrintWriter out = resp.getWriter()) {
               out.println("<!DOCTYPE html>");
               out.println("<html>");
               out.println("<head>");
               out.println("<meta charset=utf-8>");
               out.println("<title>Hola " + usernameOptional.get() + "</title>");
               out.println("<link rel='stylesheet' href='" + req.getContextPath() + "/css/styles.css'>");
               out.println("</head>");
               out.println("<body>");
               out.println("<h1>Hola " + usernameOptional.get() + " has iniciado sesión con éxito!</h1>");
               out.println("<p><a href='" + req.getContextPath() + "/index.html'>volver</a></p>");
               out.println("<p><a href='" + req.getContextPath() + "/logout'>cerrar sesión</a></p>");
               out.println("</body>");
               out.println("</html>");
           }
       } else {
           getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
       }
    }
    @Override
    protected void  doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("user");
        String password = req.getParameter("password");

        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            HttpSession session = req.getSession();
            session.setAttribute("username", username);

            // Incrementar contador
            ServletContext context = getServletContext();
            Integer loginCounter = (Integer) context.getAttribute("loginCounter");
            if (loginCounter == null) {
                loginCounter = 0;
            }
            loginCounter++;
            context.setAttribute("loginCounter", loginCounter);

            resp.sendRedirect(req.getContextPath() + "/login");
        } else {
            resp.sendRedirect(req.getContextPath() + "/login?error=1");
        }
    }
}
