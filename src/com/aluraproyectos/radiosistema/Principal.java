package com.aluraproyectos.radiosistema;

import com.aluraproyectos.radiosistema.modelos.Canciones;
import com.aluraproyectos.radiosistema.modelos.MisFavoritos;
import com.aluraproyectos.radiosistema.modelos.Podcast;

public class Principal {

    public static void main(String[] args) {
        Canciones nuevaCancion = new Canciones();

        nuevaCancion.setGenero("Heavy Metal");
        nuevaCancion.setTitulo("train");
        nuevaCancion.setDuracion(4.0);
        nuevaCancion.setTotalDeReproducciones(5);

        for (int i = 0; i < 100 ; i++) {
            nuevaCancion.meGusta();

        }

        for (int i = 0; i <  5000; i++) {
            nuevaCancion.reproduce();
        }




        System.out.println("****************");
        System.out.println("Esta cancion pertenece al genero " + nuevaCancion.getGenero());
        System.out.println("su nombre es " + nuevaCancion.getTitulo());
        System.out.println("dura " + nuevaCancion.getDuracion());
        System.out.println("y tiene un total de " + nuevaCancion.getTotalDeReproducciones());


        Podcast nuevoPodcast= new Podcast();
        nuevoPodcast.setNarrador("Alastor");
        nuevoPodcast.setTitulo("El demonio de la radio");
        nuevoPodcast.setCategoria("Social");
        nuevoPodcast.setClasificacion(8);

        for (int i = 0; i < 100 ; i++) {
            nuevoPodcast.meGusta();

        }

        for (int i = 0; i <  8000; i++) {
            nuevoPodcast.reproduce();
        }



        System.out.println("********************");
        System.out.println("el nuevo programa se llama " + nuevoPodcast.getTitulo());
        System.out.println("Presentado por " + nuevoPodcast.getNarrador());
        System.out.println("en la categoría " + nuevoPodcast.getCategoria());
        System.out.println("tiene un total de " + nuevoPodcast.getCantidadDeMeGusta());


        MisFavoritos favoritos=new MisFavoritos();
        favoritos.agregar(nuevoPodcast);
        favoritos.agregar(nuevaCancion);





    }


}
