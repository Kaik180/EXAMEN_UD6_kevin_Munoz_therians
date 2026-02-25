package org.example.therians;

import java.util.ArrayList;

public class Expediente {
    public Ciudadano getCiudadano() {
        return ciudadano;
    }

    public void setCiudadano(Ciudadano ciudadano) {
        this.ciudadano = ciudadano;
    }


    public EstadoTramite getEstado() {
        return estado;
    }

    public void setEstado(EstadoTramite estado) {
        this.estado = estado;
    }



    public ArrayList<TipoSer> getListaSeres() {
        return listaSeres;
    }

    public void setListaSeres(ArrayList<TipoSer> listaSeres) {
        this.listaSeres = listaSeres;
    }

    ArrayList<TipoSer> listaSeres= new ArrayList<>();

    public Expediente(TipoSer listaSeres, EstadoTramite estado, Ciudadano ciudadano) {
        this.listaSeres = new ArrayList<>();
        this.estado = estado;
        this.ciudadano = ciudadano;
    }

    private EstadoTramite estado;
    private Ciudadano ciudadano;

    public void insertarSeres(){

    }
    public void verTasas(){

    }

}
