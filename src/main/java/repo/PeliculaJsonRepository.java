/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repo;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Pelicula;

public class PeliculaJsonRepository {
    private ObjectMapper mapper = new ObjectMapper();

    public void guardar(List<Pelicula> lista, String ruta) throws IOException {
        mapper.writerWithDefaultPrettyPrinter().writeValue(new File(ruta), lista);
    }

    public List<Pelicula> cargar(String ruta) throws IOException {
        File archivo = new File(ruta);

        if (!archivo.exists()) {
            return new ArrayList<>();
        }

        return mapper.readValue(archivo, new TypeReference<List<Pelicula>>() {});
    }
}
