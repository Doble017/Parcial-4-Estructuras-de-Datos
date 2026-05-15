package org.example.Service;

import org.example.Model.Perfil;
import org.example.Service.PerfilService;
import org.example.Structures.TablaHashUsuarios;

public class AmistadService {

    private TablaHashUsuarios tablaUsuarios;

    public AmistadService(
            TablaHashUsuarios tablaUsuarios) {

        this.tablaUsuarios = tablaUsuarios;
    }

    /**
     * Genera amistad bidireccional.
     */
    public void generarLazo(
            int idA,
            int idB,
            int calidad) {

        Perfil perfilA =
                tablaUsuarios.buscarPerfil(idA);

        Perfil perfilB =
                tablaUsuarios.buscarPerfil(idB);

        if (perfilA == null || perfilB == null) {

            System.out.println(
                    "ERROR: Usuario no encontrado."
            );

            return;
        }

        if (perfilA.esAmigo(idB)) {

            System.out.println(
                    "Ya existe amistad."
            );

            return;
        }

        perfilA.agregarAmigo(idB, calidad);
        perfilB.agregarAmigo(idA, calidad);

        System.out.println(
                "Amistad creada correctamente."
        );
    }

}


