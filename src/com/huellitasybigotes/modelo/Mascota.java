package com.huellitasybigotes.modelo;

public class Mascota {
    private int idMascota;
    private String nombre;
    private String especie;
    private String raza;
    private int edadMeses;
    private String estadoAdopcion;

    public Mascota() {}

    public Mascota(String nombre, String especie, String raza, int edadMeses, String estadoAdopcion) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edadMeses = edadMeses;
        this.estadoAdopcion = estadoAdopcion;
    }

    public Mascota(int idMascota, String nombre, String especie, String raza, int edadMeses, String estadoAdopcion) {
        this.idMascota = idMascota;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edadMeses = edadMeses;
        this.estadoAdopcion = estadoAdopcion;
    }

    public int getIdMascota() { return idMascota; }
    public void setIdMascota(int idMascota) { this.idMascota = idMascota; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }
    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }
    public int getEdadMeses() { return edadMeses; }
    public void setEdadMeses(int edadMeses) { this.edadMeses = edadMeses; }
    public String getEstadoAdopcion() { return estadoAdopcion; }
    public void setEstadoAdopcion(String estadoAdopcion) { this.estadoAdopcion = estadoAdopcion; }

    @Override
    public String toString() {
        return "Mascota [ID=" + idMascota + ", Nombre=" + nombre + ", Especie=" + especie +
               ", Raza=" + raza + ", Edad(meses)=" + edadMeses + ", Estado=" + estadoAdopcion + "]";
    }
}
