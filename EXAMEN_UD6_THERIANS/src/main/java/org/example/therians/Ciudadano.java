package org.example.therians;

public class Ciudadano extends Persona {


    public Ciudadano(String nombre, String poblacion, String dni) {
        super(nombre, poblacion);
        this.dni=dni;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    private String dni;

    public void abonarTasas(Expediente expediente){

    }
    @Override
    public void mostrarTipoPersona() {
        System.out.println("Civil");

    }

}
