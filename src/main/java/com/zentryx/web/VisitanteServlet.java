package com.zentryx.web;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/registrar")
public class VisitanteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("mensaje", "Bienvenido a Zentryx");
        request.getRequestDispatcher("/index.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String documento = request.getParameter("documento");

        request.setAttribute("nombre", nombre);
        request.setAttribute("documento", documento);
        request.setAttribute("mensaje", "Visitante registrado correctamente");

        request.getRequestDispatcher("/resultado.jsp")
               .forward(request, response);
    }
}