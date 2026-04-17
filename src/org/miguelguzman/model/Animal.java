/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.miguelguzman.model;

/**
 *
 * @author informatica
 */
public class Animal {

    private String nombre; 

    private String color; 

    private int edad; 

    private double peso;

    private double altura;


    //metodo 

    public void hablar(){

        System.out.println("El animal emite sonido");

    }

    //Setter y getter 

    public String getNombre(){

        return this.nombre; 

}

    public void  setNombre(String nombre){

        this.nombre = nombre;

    }

    //Setter y getter 

    public String getColor(){

        return this.color; 

}

    public void  setColor(String color){

        this.color = color;

    }

    //Setter y getter 

    public int getEdad(){

        return this.edad; 

}

    public void  setEdad(int edad){

        this.edad = edad;

    }

    public double getPeso(){

        return this.peso; 

}

    public void setPeso(double peso){

        this.peso = peso;

    }

    //Setter y getter 

    public double getAltura(){

        return this.altura; 

}

    public void  setAltura(double altura){

        this.altura = altura;
    }
   }    


 