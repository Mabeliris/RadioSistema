package com.aluraproyectos.radiosistema.modelos;

public class Canciones extends Audio{

    private String genero;


    @Override
    public int getClasificacion() {
        if(getCantidadDeMeGusta()>5000){
            return 8;
        }else {
            return 4;
        }
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}
