/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Objects;

/**
 *
 * @author davin
 */
public class Pelicula {
    String id; 
    String nombre;
    String director;
    int anio;
    public Pelicula (String id, String nombre,String director, int anio){
        this.id=id;
        this.nombre=nombre;
        this.director=director;
        this.anio=anio;
         }
    public Pelicula () {}
    //metodos setter
    public void setId (String id){this.id=id;}
    public void setNombre (String nombre){this.nombre=nombre;}
    public void setDirector (String director){this.director=director;}
    public void setanio (int anio){this.anio=anio;}
    //metodos getter
    public String getNombre (){return this.nombre;}
    public String getDirector (){return this.director;} 
    public String getId (){return this.id;} 
    public int getAnio (){return this.anio;} 
    
    @Override 
    public String toString (){return " pelicula nombre " + nombre + " director " + director + " anio " + anio;}

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Pelicula other = (Pelicula) obj;
        return Objects.equals(this.id, other.id);
    }
    
   
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 23 * hash + Objects.hashCode(this.id);
        return hash;
    }
    
    
       
    
    
    
}
