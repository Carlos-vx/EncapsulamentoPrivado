/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.encapsulamentoprivado;

/**
 *
 * @author CARLOSDANIELCAMPOSSI
 */
public class Pessoa {
    
    private String nome;
    private int idade;
    
    public String getNome () {
        return this.nome; 
    }
    
    public void setNome (String novoNome) {
        this.nome = novoNome;
    }
    
    public int getIdade () {
        return this.idade;
    }
    
    public void setIdade (int novaIdade) {
        if (novaIdade > 0 && novaIdade < 120) {
            this.idade = novaIdade;
        } else {
            System.out.println("Erro: idade ivalida !!!!!");
        }
        
    }
    
    
    
    
}
