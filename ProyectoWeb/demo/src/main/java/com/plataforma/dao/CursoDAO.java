package com.plataforma.dao;

import com.plataforma.config.Conexion;
import com.plataforma.model.Curso;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {

    public List<Curso> listar() {
        List<Curso> lista = new ArrayList<>();
        // Query simple para evitar errores de JOIN si no tienes datos en las otras tablas
        // Si tienes datos, puedes descomentar los JOIN
        String sql = "SELECT * FROM cursos"; 
        
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Curso c = new Curso();
                c.setId(rs.getInt("id_curso"));
                c.setTitulo(rs.getString("titulo"));
                c.setDescripcion(rs.getString("descripcion")); // Aquí lee la columna
                c.setNivel(rs.getString("nivel"));
                c.setIdInstructor(rs.getInt("id_instructor"));
                c.setIdCategoria(rs.getInt("id_categoria"));
                lista.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Curso obtenerPorId(int id) {
        Curso c = null;
        String sql = "SELECT * FROM cursos WHERE id_curso = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    c = new Curso();
                    c.setId(rs.getInt("id_curso"));
                    c.setTitulo(rs.getString("titulo"));
                    c.setDescripcion(rs.getString("descripcion"));
                    c.setNivel(rs.getString("nivel"));
                    c.setIdInstructor(rs.getInt("id_instructor"));
                    c.setIdCategoria(rs.getInt("id_categoria"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return c;
    }

    public boolean insertar(Curso curso) {
        String sql = "INSERT INTO cursos (titulo, descripcion, nivel, id_instructor, id_categoria) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, curso.getTitulo());
            ps.setString(2, curso.getDescripcion());
            ps.setString(3, curso.getNivel());
            ps.setInt(4, curso.getIdInstructor());
            ps.setInt(5, curso.getIdCategoria());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizar(Curso curso) {
        String sql = "UPDATE cursos SET titulo=?, descripcion=?, nivel=?, id_instructor=?, id_categoria=? WHERE id_curso=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, curso.getTitulo());
            ps.setString(2, curso.getDescripcion());
            ps.setString(3, curso.getNivel());
            ps.setInt(4, curso.getIdInstructor());
            ps.setInt(5, curso.getIdCategoria());
            ps.setInt(6, curso.getId());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public void eliminar(int id) {
        String sql = "DELETE FROM cursos WHERE id_curso=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}