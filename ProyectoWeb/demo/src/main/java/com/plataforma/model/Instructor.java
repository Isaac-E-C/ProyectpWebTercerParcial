package com.plataforma.model;

public class Instructor {
    private int id;
    private String nombre;
    private String email;
    private String especialidad;

    public Instructor() {
    }

    public Instructor(int id, String nombre, String email, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.especialidad = especialidad;
    }

    // --- GETTERS Y SETTERS OBLIGATORIOS ---
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}

 