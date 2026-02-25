package org.example.therians;

public abstract class Persona {

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPoblacion() {
        return poblacion;
    }

    public void setPoblacion(String poblacion) {
        this.poblacion = poblacion;
    }


    public Persona(String nombre, String poblacion) {
        this.nombre = nombre;
        this.poblacion = poblacion;
    }

    private String nombre;
    private String poblacion;

    public void mostrarTipoPersona() {

    }
}
