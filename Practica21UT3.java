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
public class Practica21UT3 {
    
    public static void main(String[] args) {
        
        try {
         
            System.out.println("Hola usuario!");
            System.out.println("----------------");
            System.out.println("Introduce 2 numeros ENTEROS entre el 1 al 100.");
            System.out.println("Numero 1: ");
            Scanner sc = new Scanner(System.in);
            int num1 = sc.nextInt();sc.nextLine();
            System.out.println("Numero 2: ");
            int num2 = sc.nextInt();sc.nextLine();
            
            if (num1 > 0 && num1 < 101 && num2 > 0 && num2 < 101) {
            
            System.out.println("Los numeros introducidos son correctos!");
            System.out.println("Has introducido "+num1+" y "+num2+"!");
            
        } else {
            
            System.out.println("El numero debe ser un entero entre el 1 y el 100 :(");
                
            }
            
            
        } catch (Exception ex) {
            
            System.out.println("El numero debe ser un entero entre el 1 y el 100 :(");
            
        }
        
    }
    
}
