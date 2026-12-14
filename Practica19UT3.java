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
public class Practica19UT3 {

    public static void main(String[] args) {

        System.out.println("Introducir un número: ");
        Scanner sc = new Scanner(System.in);
        int numero = 0, division = 0;
        numero = sc.nextInt();
        division = 5 / numero;
        System.out.println("El número introducido es: " + numero
                + " y la división de 5/" + numero + " da: " + division);

    }

    //El error principal que lanza es: java.util.InputMismatchException
    
}
