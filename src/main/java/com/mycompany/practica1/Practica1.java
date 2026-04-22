/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practica1;

import model.Pelicula;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import repo.PeliculaCsvRepository;
import repo.PeliculaJsonRepository;
import repo.PeliculaXmlRepository;
import util.AppPaths;

/**
 *
 * @author davin
 */
public class Practica1 {

    static List <Pelicula> listaPeliculas=new ArrayList<>();
    static PeliculaCsvRepository repositorioCsv = new PeliculaCsvRepository();
    static PeliculaJsonRepository repositorioJson = new PeliculaJsonRepository();
    static PeliculaXmlRepository repositorioXml = new PeliculaXmlRepository();
    public static void main(String[] args) {
        System.out.println("Menu");
       
        Scanner scanner= new Scanner (System.in);
        int opcion=0;
        while (opcion!=12){
        
      
        System.out.println ("1 Listar elementos");
        System.out.println ("2 Anadir elemento");
        System.out.println ("3 Eliminar elemento por id");
        System.out.println ("4 Buscar elemento por id");
        System.out.println("5 Guardar películas en CSV");
        System.out.println("6 Cargar películas desde CSV");
        System.out.println("7 Guardar películas en JSON");
        System.out.println("8 Cargar películas desde JSON");
        System.out.println("9 Guardar películas en XML");
        System.out.println("10 Cargar películas desde XML");
        System.out.println("11 Convertir CSV a JSON");
        System.out.println("12 Salir");
       
        opcion= scanner.nextInt();
        scanner.nextLine();
            if (opcion==1) {System.out.println ("1 Listar elementos");
            for (int i=0; i<listaPeliculas.size();i++){System.out.println(listaPeliculas.get(i));}
                    
          } else if (opcion==2) {System.out.println ("2 Anadir elemento");
          
             System.out.println ("ingrese el id de la pelicula");
             String idPelicula= scanner.nextLine();
             
             System.out.println ("ingrese el nombre de la pelicula");
             String nombrePelicula= scanner.nextLine();
             
             System.out.println ("ingrese el director de la pelicula");
             String directorPelicula= scanner.nextLine();
             
             System.out.println ("ingrese el anio de la pelicula");
             int anioPelicula= scanner.nextInt();
             
             Pelicula pelicula=new Pelicula (idPelicula,nombrePelicula,directorPelicula,anioPelicula);
             listaPeliculas.add(pelicula);
             
             
            }
           else if (opcion==3) {System.out.println ("3 Eliminar elemento por id");
           
           System.out.print("Ingrese el id de la película que desea eliminar ");
        String idPelicula = scanner.nextLine();

        Pelicula peliculaEncontrada = buscarPeliculaEnListaPorId(idPelicula);

        if (peliculaEncontrada == null) {
            System.out.println("No se encontró la película");
        } else {
            listaPeliculas.remove(peliculaEncontrada);
            System.out.println("Película eliminada correctamente");
        }
    
           
           }
           else if (opcion==4) {System.out.println ("4 Buscar elemento por id");
                System.out.print("Ingrese el id de la película que desea buscar ");
        String idPelicula = scanner.nextLine();

        Pelicula peliculaEncontrada = buscarPeliculaEnListaPorId(idPelicula);

        if (peliculaEncontrada == null) {
            System.out.println("No se encontró la película.");
        } else {
            System.out.println("Película encontrada");
            System.out.println(peliculaEncontrada);
        }}
           else if (opcion == 5) {
                guardarPeliculasEnCsv();
            } else if (opcion == 6) {
                cargarPeliculasDesdeCsv();
            } else if (opcion == 7) {
                guardarPeliculasEnJson();
            } else if (opcion == 8) {
                cargarPeliculasDesdeJson();
            } else if (opcion == 9) {
                guardarPeliculasEnXml();
            } else if (opcion == 10) {
                cargarPeliculasDesdeXml();
            } else if (opcion == 11) {
                convertirArchivoCsvAJson();
            } else if (opcion == 12) {
                System.out.println("Programa finalizado.");
            } else {
                System.out.println("Opción no válida.");
            }
            
            
       
        
        
        
        } 
        
        
                
    }
    public static void cargarPeliculasDesdeCsv() {
        try {
            listaPeliculas = repositorioCsv.cargar(AppPaths.CSV_FILE);
            System.out.println("Películas cargadas desde archivo CSV.");
        } catch (Exception e) {
            System.out.println("Error al cargar desde CSV " + e.getMessage());
        }
    }

    public static void guardarPeliculasEnJson() {
        try {
            repositorioJson.guardar(listaPeliculas, AppPaths.JSON_FILE);
            System.out.println("Películas guardadas en archivo JSON");
        } catch (Exception e) {
            System.out.println("Error al guardar en JSON " + e.getMessage());
        }
    }

    public static void cargarPeliculasDesdeJson() {
        try {
            listaPeliculas = repositorioJson.cargar(AppPaths.JSON_FILE);
            System.out.println("Películas cargadas desde archivo JSON");
        } catch (Exception e) {
            System.out.println("Error al cargar desde JSON " + e.getMessage());
        }
    }

    public static void guardarPeliculasEnXml() {
        try {
            repositorioXml.guardar(listaPeliculas, AppPaths.XML_FILE);
            System.out.println("Películas guardadas en archivo XML");
        } catch (Exception e) {
            System.out.println("Error al guardar en XML " + e.getMessage());
        }
    }

    public static void cargarPeliculasDesdeXml() {
        try {
            listaPeliculas = repositorioXml.cargar(AppPaths.XML_FILE);
            System.out.println("Películas cargadas desde archivo XML");
        } catch (Exception e) {
            System.out.println("Error al cargar desde XML " + e.getMessage());
        }
    }

    public static void convertirArchivoCsvAJson() {
        try {
            List<Pelicula> peliculasDelCsv = repositorioCsv.cargar(AppPaths.CSV_FILE);
            repositorioJson.guardar(peliculasDelCsv, AppPaths.JSON_FILE);
            System.out.println("Conversión de CSV a JSON realizada correctamente");
        } catch (Exception e) {
            System.out.println("Error al convertir de CSV a JSON " + e.getMessage());
        }
    }
     public static void guardarPeliculasEnCsv() {
        try {
            repositorioCsv.guardar(listaPeliculas, AppPaths.CSV_FILE);
            System.out.println("Películas guardadas en archivo CSV");
        } catch (Exception e) {
            System.out.println("Error al guardar en CSV " + e.getMessage());
        }
    }
     public static Pelicula buscarPeliculaEnListaPorId(String idBuscado) {
        for (Pelicula pelicula : listaPeliculas) {
            if (pelicula.getId().equals(idBuscado)) {
                return pelicula;
            }
        }
        return null;
    }
}

