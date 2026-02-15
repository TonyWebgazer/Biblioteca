/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.biblioteca;

/**
 *
 * @author anton
 */
public class Biblioteca {
     public static void main(String[] args) {
       Llibre llibrePricipal = new Llibre("Tirant lo Blanc", "Joanot Martorell", 10, 19.95f);

        gestionarLlibre(llibrePricipal, 0, 0);
   
    }

    public static void gestionarLlibre(Llibre llibrePricipal, int quantitatAPrestar, int quantitatARetornar) {
        llibrePricipal.mostrarDades();
        System.out.println();
        try {
            llibrePricipal.prestarLlibre(3);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
        llibrePricipal.retornarLlibre(2);
        System.out.println();
        llibrePricipal.mostrarDades();
    }

}
