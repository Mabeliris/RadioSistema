package com.aluraproyectos.radiosistema.modelos;

public class Audio {

  private String titulo;
  private double duracion;
  private int totalDeReproducciones;
  private  int cantidadDeMeGusta;
  private int clasificacion;

   public void meGusta(){
       this.cantidadDeMeGusta++;
   }

   public void reproduce(){
       this.totalDeReproducciones++;
   }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getDuracion() {
        return duracion;
    }

    public void setDuracion(double duracion) {
        this.duracion = duracion;
    }

    public int getTotalDeReproducciones() {
        return totalDeReproducciones;
    }

    public void setTotalDeReproducciones(int totalDeReproducciones) {
        this.totalDeReproducciones = totalDeReproducciones;
    }

    public int getCantidadDeMeGusta() {
        return cantidadDeMeGusta;
    }

    public void setCantidadDeMeGusta(int cantidadDeMeGusta) {
        this.cantidadDeMeGusta = cantidadDeMeGusta;
    }

    public int getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(int clasificacion) {
        this.clasificacion = clasificacion;
    }
}
