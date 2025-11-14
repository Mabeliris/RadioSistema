package com.aluraproyectos.radiosistema.modelos;

public class Podcast extends Audio{

   private String narrador;
   private String categoria;

    public String getNarrador() {
        return narrador;
    }

    public void setNarrador(String narrador) {
        this.narrador = narrador;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public int getClasificacion() {
        if(getTotalDeReproducciones()>8000){
            return 9;
        }else{
            return 4;
        }
    }
}
