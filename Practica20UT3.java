/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package almacendeprogramas;

import java.util.Scanner;

/**
 *
 * @author Jesus Ferraz
 */
public class Practica20UT3 {

    public static void main(String[] args) {
  
            int numero = 0;
            boolean tengoNumeroValido = false;
            int division = 0;
            do {
                try {
                    System.out.println("Introducir un número: ");
                    Scanner sc = new Scanner(System.in);
                    numero = sc.nextInt();
                    division = 5 / numero;

                    tengoNumeroValido = true;
                } catch (Exception ex) {
                    System.out.println("Se debe introducir un número válido");
                    tengoNumeroValido = false;
                }
            } while (!tengoNumeroValido);
            System.out.println("El número introducido es: " + numero
                    + " y la división de 5/" + numero + " da: " + division);

    }

    //No da un error, en su lugar da un mensaje de que se debe introducir un numero valido.
    // el mensaje que se da me parece lógico, solo veo que a lo mejor le falta desarrollarlo poner algo como "Pon un numero mayor al 0"
    
}
