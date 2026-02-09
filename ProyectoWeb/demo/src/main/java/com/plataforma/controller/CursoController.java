package com.plataforma.controller;

import com.plataforma.dao.CursoDAO;
import com.plataforma.model.Curso;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "CursoController", urlPatterns = {"/CursoController"})
public class CursoController extends HttpServlet {

    private CursoDAO cursoDAO = new CursoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        switch (accion) {
            case "nuevo":
                request.getRequestDispatcher("views/curso-form.jsp").forward(request, response);
                break;
            case "editar":
                try {
                    int id = Integer.parseInt(request.getParameter("id"));
                    Curso c = cursoDAO.obtenerPorId(id);
                    request.setAttribute("curso", c);
                    request.getRequestDispatcher("views/curso-form.jsp").forward(request, response);
                } catch(Exception e) {
                    response.sendRedirect("CursoController");
                }
                break;
            case "eliminar":
                try {
                    int id = Integer.parseInt(request.getParameter("id"));
                    cursoDAO.eliminar(id);
                } catch(Exception e) { e.printStackTrace(); }
                response.sendRedirect("CursoController");
                break;
            default:
                List<Curso> lista = cursoDAO.listar();
                request.setAttribute("listCurso", lista);
                request.getRequestDispatcher("views/curso-lista.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        
        String titulo = request.getParameter("titulo");
        String descripcion = request.getParameter("descripcion");
        String nivel = request.getParameter("nivel");
        int idInstructor = Integer.parseInt(request.getParameter("idInstructor"));
        int idCategoria = Integer.parseInt(request.getParameter("idCategoria") != null ? request.getParameter("idCategoria") : "0");

        Curso curso = new Curso();
        curso.setTitulo(titulo);
        curso.setDescripcion(descripcion);
        curso.setNivel(nivel);
        curso.setIdInstructor(idInstructor);
        curso.setIdCategoria(idCategoria);

        if ("actualizar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            curso.setId(id);
            cursoDAO.actualizar(curso);
        } else {
            cursoDAO.insertar(curso);
        }
        response.sendRedirect("CursoController");
    }
}