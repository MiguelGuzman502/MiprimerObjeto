/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.miguelguzman.system;
import org.miguelguzman.model.perro;
import org.miguelguzman.model.gato;

public class Principal {
    public static void main(String[] args) {
        System.out.println("Hola mundo es mi primer objeto(aun no esta");
        //instancia del clase perro: new
        perro tommy = new perro();
        //tommy.nombre = "patricio";
        System.out.println("Nombre: "+tommy.getNombre()+".");
        tommy.setNombre("Tommy");
        System.out.println("Nombre despues del set:" + tommy.getNombre());
        System.out.println("color:"+ tommy.getColor() + ".");
        tommy.setColor("verde");
        System.out.println("Color despues del set:"+ tommy.getColor());
     //   gato pablo  = new gato ("Pablo","blanco");
        
       // tommy.ladrar();
      //  pablo.maullar ();
        
        
        //System.out.println("Esta vivooooooooo!");
    }
   
   }

