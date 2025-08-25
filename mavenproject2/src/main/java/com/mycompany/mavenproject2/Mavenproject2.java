/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject2;

/**
 *
 * @author Aluno
 */
public class Mavenproject2 {

    public static void main(String[] args) {
        double gasolina = 5.00;
        double etanol = 3.40;
        
        double limite  = gasolina * 0.7;
        
        if (etanol <= limite){
            System.out.println("Vale mais a pena abastecer com ETANOL");
        } else{
            System.out.println("Vale mais a pena abastecer com GASOLINA");
        }
        
         
        }
}
