package com.plataforma.dao;

import com.plataforma.config.Conexion;
import com.plataforma.model.Instructor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class InstructorDAO {

    public List<Instructor> listar() {
        List<Instructor> lista = new ArrayList<>();
        String sql = "SELECT * FROM instructores";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Instructor i = new Instructor();
                i.setId(rs.getInt("id_instructor"));
                i.setNombre(rs.getString("nombre"));
                i.setEmail(rs.getString("email"));
                i.setEspecialidad(rs.getString("especialidad"));
                lista.add(i);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }

    public boolean insertar(Instructor instructor) {
        String sql = "INSERT INTO instructores (nombre, email, especialidad) VALUES (?, ?, ?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, instructor.getNombre());
            ps.setString(2, instructor.getEmail());
            ps.setString(3, instructor.getEspecialidad());
            ps.executeUpdate();
            return true;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM instructores WHERE id_instructor=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
    
    public Instructor obtenerPorId(int id) {
        Instructor i = null;
        String sql = "SELECT * FROM instructores WHERE id_instructor=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    i = new Instructor();
                    i.setId(rs.getInt("id_instructor"));
                    i.setNombre(rs.getString("nombre"));
                    i.setEmail(rs.getString("email"));
                    i.setEspecialidad(rs.getString("especialidad"));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return i;
    }
    
    public boolean actualizar(Instructor instructor) {
        String sql = "UPDATE instructores SET nombre=?, email=?, especialidad=? WHERE id_instructor=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, instructor.getNombre());
            ps.setString(2, instructor.getEmail());
            ps.setString(3, instructor.getEspecialidad());
            ps.setInt(4, instructor.getId());
            ps.executeUpdate();
            return true;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }
}