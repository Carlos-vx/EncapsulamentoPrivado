/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.encapsulamentoprivado;

/**
 *
 * @author CARLOSDANIELCAMPOSSI
 */
public class AulaPOOPrivado {
    public static void main (String [] args) {
        
        Pessoa p1 = new Pessoa ();
        
        p1.setNome ("Carlos");
        p1.setIdade (- 10);
        
        System.out.println("Nome : " + p1.getNome());
        System.out.println("Idade : " + p1.getIdade());
        
        
        
        
    }
}
