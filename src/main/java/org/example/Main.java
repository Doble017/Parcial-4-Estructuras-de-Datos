package org.example;

import org.example.Service.AmistadService;
import org.example.Service.CargaService;
import org.example.Service.PerfilService;
import org.example.Service.SugerenciaService;
import org.example.Structures.TablaHashUsuarios;
import org.example.Model.Interaccion;
import org.example.Model.TipoInteraccion;
import org.example.Service.InteraccionService;

import java.util.ArrayList;
import java.util.List;


/**
 * Clase principal del sistema
 * Conecta-DS.
 */
public class Main {

    public static void main(String[] args) {

        // =========================
        // TABLA HASH PRINCIPAL
        // =========================

        TablaHashUsuarios tabla =
                new TablaHashUsuarios();

        // =========================
        // SERVICIOS
        // =========================

        InteraccionService interaccionService =
                new InteraccionService(tabla);

        PerfilService perfilService =
                new PerfilService(tabla);

        AmistadService amistadService =
                new AmistadService(tabla);

        SugerenciaService sugerenciaService =
                new SugerenciaService(tabla);

        CargaService cargaService =
                new CargaService(perfilService);

        // =========================
        // RUTA ARCHIVO JSON
        // =========================

        String rutaUsuarios =
                "usuarios.json";

        // =========================
        // CARGA MASIVA
        // =========================

        System.out.println(
                "\n=== CARGANDO PERFILES ==="
        );

        cargaService.cargarPerfilesJSON(
                rutaUsuarios
        );

        // =========================
        // GENERAR AMISTADES
        // =========================

        System.out.println(
                "\n=== GENERANDO AMISTADES ==="
        );

        List<Integer> idsUsuarios = new ArrayList<>(tabla.obtenerTodos().keySet());
        amistadService.generarLazosMasivosConCalidades(idsUsuarios);
        amistadService.mostrarComponentesConectados();
        amistadService.mostrarArbolesBinariosDeUsuarios();

        System.out.println(
                "\n=== INTERACCIONES ==="
        );

        interaccionService.registrarInteraccion(
                new Interaccion(
                        1,
                        2,
                        TipoInteraccion.MENSAJE
                )
        );

        interaccionService.registrarInteraccion(
                new Interaccion(
                        1,
                        2,
                        TipoInteraccion.COMENTARIO
                )
        );

        // =========================
        // MOSTRAR AMIGOS
        // =========================

        System.out.println(
                "\n=== AMIGOS DE ANA ==="
        );

        tabla.buscarPerfil(1)
                .mostrarAmigos();

        // =========================
        // SUGERENCIAS NORMALES
        // =========================

        sugerenciaService.sugerirAmigos(1);

        // =========================
        // SUGERENCIAS FILTRADAS
        // =========================

        sugerenciaService.sugerirAmigos(
                1,
                "Femenino",
                20,
                25
        );
    }
}