package repo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Pelicula;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author davin
 */
public class PeliculaCsvRepository {
public void guardar(List<Pelicula> lista, String ruta) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            for (Pelicula p : lista) {
                bw.write(p.getId() + ";" + p.getNombre() + ";" + p.getDirector() + ";" + p.getAnio());
                bw.newLine();
            }
        }
    }

    public List<Pelicula> cargar(String ruta) throws IOException {
        List<Pelicula> lista = new ArrayList<>();
        File archivo = new File(ruta);

        if (!archivo.exists()) {
            return lista;
        }

        BufferedReader br = new BufferedReader(new FileReader(archivo));
        String linea;

        while ((linea = br.readLine()) != null) {
            String[] partes = linea.split(";");
            if (partes.length == 4) {
                String id = partes[0];
                String nombre = partes[1];
                String creador = partes[2];
                int anyo = Integer.parseInt(partes[3]);

                lista.add(new Pelicula(id, nombre, creador, anyo));
            }
        }

        br.close();
        return lista;
    }
}    

