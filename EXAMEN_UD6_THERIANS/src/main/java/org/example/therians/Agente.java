package org.example.therians;

import java.util.Scanner;

public class Agente extends Persona implements AccionesPoliciales {
    public static int contador=1;

    public Agente(int suId, int suAcceso) {
        super("","");

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCodigo_acceso() {
        return codigo_acceso;
    }

    public void setCodigo_acceso(int codigo_acceso) {
        this.codigo_acceso = codigo_acceso;
    }


    public Agente(String nombre ,String poblacion , int codigo_acceso) {
        super(nombre, poblacion);
        this.id = calcularID();
        this.codigo_acceso = codigo_acceso;
        contador++;

    }

    private int id;
    private int codigo_acceso;


    public boolean login(){

        boolean controlador=false;
            for (Agente a : CensoMutxamelApp.agentesPoliciaRegistrados){
                if (a.getId()==a.getId()){
                    if (a.getCodigo_acceso()==a.getCodigo_acceso()){
                        System.out.println("Bienvenido, "+a.getNombre());
                        controlador=true;
                    }
                }
            }



        return false;
    }
    @Override
    public void mostrarTipoPersona() {
        System.out.println("Autoridad");

    }
    public int calcularID(){
        return contador;
    }


    @Override
    public Ciudadano solicitarDatosCiudadano() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Bienvenido" + CensoMutxamelApp.agentesPoliciaRegistrados.get(1).getNombre());
        System.out.println("Creando expediente...");
        System.out.println("Introduce los datos del Ciudadano a registrar");
        System.out.println("Nombre:");
        String nombre = teclado.nextLine();
        System.out.println("Poblacion:");
        String poblacion = teclado.nextLine();
        System.out.println("DNI");
        String dni = teclado.nextLine();
        System.out.println("Expediente para el ciudadano "+ nombre +" creado.");
        Ciudadano jorge = new Ciudadano(nombre,poblacion,dni);
        CensoMutxamelApp.listaExpedientes.add(new Expediente(TipoSer.THERIAN,EstadoTramite.INICIADO,jorge));
        return null;

    }

    @Override
    public Expediente crearExpediente() {
        solicitarDatosCiudadano();
        return CensoMutxamelApp.listaExpedientes.get(0);
    }

    @Override
    public void siguienteEstado(Expediente expediente) {

    }

    @Override
    public void archivarExpediente(Expediente expediente) {

    }
}
