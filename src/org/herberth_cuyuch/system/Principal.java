/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.herberth_cuyuch.system;
import org.herberth_cuyuch.model.Perro;
/**
 *
 * @Herberth Esteban Cuyuch Arevalo
 */
public class Principal {
     public static void main(String[] args) {
     
         System.out.println("Hola, mundo!");
         
         Perro perro1 = new Perro();
         perro1.setNombre("Chuleta");
         System.out.println("El nombre del perro " + perro1.getNombre());
         
         perro1.traerPelota();
         
    }
}
