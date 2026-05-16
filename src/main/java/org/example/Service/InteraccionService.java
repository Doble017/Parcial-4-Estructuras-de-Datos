package org.example.Service;

import org.example.Model.Interaccion;
import org.example.Model.Perfil;
import org.example.Model.TipoInteraccion;
import org.example.Structures.TablaHashUsuarios;

public class InteraccionService {

    private TablaHashUsuarios tablaUsuarios;

    //Constructor
    public InteraccionService(TablaHashUsuarios tablaUsuarios){

        this.tablaUsuarios = tablaUsuarios;
    }

    /**
     * Procesa la interaccion
     */

    public void registrarInteraccion(Interaccion interaccion){

        Perfil origen = tablaUsuarios.buscarPerfil(interaccion.getUserOrigen());

        Perfil destino = tablaUsuarios.buscarPerfil(interaccion.getUserDestino());

        if (origen == null || destino == null) {
            System.out.println("Usuario de origen o destino no encontrado");
            return;
        }

        if(!origen.esAmigo(destino.getUserId())){

            System.out.println("No existe amistad");
            return;
        }

        int incremento = calcularIncremento(interaccion.getTipo());

        origen.incrementarCalidadAmistad(destino.getUserId(), incremento);

        System.out.println("\nInteraccion registrada");

        System.out.println(interaccion);

        System.out.println("Calidad incrementada + " + incremento);




    }

    /**
     * Define incremento por tipo
     */

    private int calcularIncremento(TipoInteraccion tipo){

        switch (tipo){
            case LIKE:
                return 1;

            case REACCION:
                return  2;

            case COMENTARIO:
                return 3;

            case MENSAJE:
                return 4;

            default:
                return 1;
        }
    }
}
