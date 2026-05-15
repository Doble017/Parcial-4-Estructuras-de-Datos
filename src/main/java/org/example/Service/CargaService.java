package org.example.Service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.example.Model.Perfil;
import org.example.Model.PerfilDTO;

import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.List;

public class CargaService {

    private PerfilService perfilService;

    public CargaService(PerfilService perfilService){

        this.perfilService = perfilService;
    }

    /**
     * carga perfiles desde JSON
     */
    public void cargarPerfilesJSON(String rutaArchivo){

        try {
            Gson gson = new Gson();

            Type listaPerfiles = new TypeToken<List<PerfilDTO>>(){

            }.getType();

            List<PerfilDTO> perfiles = gson.fromJson(new FileReader(rutaArchivo), listaPerfiles);

            for(PerfilDTO dto : perfiles){

                perfilService.crearPerfil(dto.getId(),dto.getNombre(),dto.getEdad(),dto.getGenero());

            }
        }catch (Exception e){
            System.out.println("Error en la carga de JSON: " + e.getMessage());
        }
    }

}

