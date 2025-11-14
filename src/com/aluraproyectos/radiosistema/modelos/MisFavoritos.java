package com.aluraproyectos.radiosistema.modelos;

public class MisFavoritos {

    public void agregar(Audio audio){
        if(audio.getClasificacion()>=8){
            System.out.println(audio.getTitulo() + " es uno de los favoritos");
        }else{
            System.out.println(audio.getTitulo() + " no le fue tan bien en popularidad");
        }
    }
}
