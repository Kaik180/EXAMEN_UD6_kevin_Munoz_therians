package org.example.therians;

import java.util.ArrayList;
import java.util.Scanner;

public class CensoMutxamelApp {
    public static ArrayList<Agente> agentesPoliciaRegistrados = new ArrayList<>();
    public static ArrayList<Expediente> listaExpedientes = new ArrayList<>();
    static Scanner teclado = new Scanner(System.in);
    static void main() {

        agentesPoliciaRegistrados.add(new Agente("Luisa","Mutxamel",2334));
        agentesPoliciaRegistrados.add(new Agente("Raul","Mutxamel",1234));
        System.out.println("Agente "+ agentesPoliciaRegistrados.get(0).getNombre()+ " registrado. tu ID es: "+ agentesPoliciaRegistrados.get(0).getId());
        System.out.println("Agente "+ agentesPoliciaRegistrados.get(1).getNombre()+ " registrado. tu ID es: "+ agentesPoliciaRegistrados.get(1).getId());
        System.out.println("=== BIENVENIDO A LA APP DEL CENSO DE BESTIAS DE MUTXAMEL ===");
            System.out.println("introduce tu ID: ");
            int suId = teclado.nextInt();
            System.out.println("introduce tu codigo de acceso: ");
            int suAcceso = teclado.nextInt();
            Agente agente = new Agente(suId,suAcceso);
            if (agente.login()){
                System.out.println("Bienvenido "+ agente.getNombre());
            }
            Agente prueba = new Agente("Raul","Mutxamel",2233);
            Expediente expediente = agente.crearExpediente();
            listaExpedientes.add(expediente);
            listaExpedientes.get(0).insertarSeres();




    }
    public void verExpedientes(){

    }


}
