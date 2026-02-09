package com.plataforma.controller;

import com.plataforma.dao.InstructorDAO;
import com.plataforma.model.Instructor;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "InstructorController", urlPatterns = {"/InstructorController"})
public class InstructorController extends HttpServlet {

    private InstructorDAO instructorDAO = new InstructorDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        switch (accion) {
            case "nuevo":
                request.getRequestDispatcher("views/instructor-form.jsp").forward(request, response);
                break;
            case "editar":
                int id = Integer.parseInt(request.getParameter("id"));
                Instructor i = instructorDAO.obtenerPorId(id);
                request.setAttribute("instructor", i);
                request.getRequestDispatcher("views/instructor-form.jsp").forward(request, response);
                break;
            case "eliminar":
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                instructorDAO.eliminar(idEliminar);
                response.sendRedirect("InstructorController");
                break;
            default:
                List<Instructor> lista = instructorDAO.listar();
                request.setAttribute("listInstructores", lista);
                request.getRequestDispatcher("views/instructor-lista.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        String nombre = request.getParameter("nombre");
        String email = request.getParameter("email");
        String especialidad = request.getParameter("especialidad");

        Instructor instructor = new Instructor();
        instructor.setNombre(nombre);
        instructor.setEmail(email);
        instructor.setEspecialidad(especialidad);

        if ("actualizar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            instructor.setId(id);
            instructorDAO.actualizar(instructor);
        } else {
            instructorDAO.insertar(instructor);
        }
        response.sendRedirect("InstructorController");
    }
}