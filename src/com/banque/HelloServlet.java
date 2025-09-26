package com.banque;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/*")
public class HelloServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        System.out.println("Tonga teto ah tao amle .jar creer ! ");
        // Récupération de l’URL complète
        String urlComplete = request.getRequestURL().toString();
        String uri = request.getRequestURI();
        String query = request.getQueryString();

        response.getWriter().println("<h1>Hello depuis mon premier Servlet !</h1>");
        response.getWriter().println("<p><b>URL complète :</b> " + urlComplete + "</p>");
        response.getWriter().println("<p><b>URI :</b> " + uri + "</p>");
        if (query != null) {
            response.getWriter().println("<p><b>Paramètres :</b> " + query + "</p>");
        }
    }
}
