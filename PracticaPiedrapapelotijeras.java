/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

import java.util.Scanner;

/**
 *
 * @author Jesús Ferraz
 */
public class PracticaPiedrapapelotijeras {

    /* Piedra: 1 Papel: 2 Tijeras: 3 */
    /**
     * Función usada para que la IA juegue Piedra (1) Papel (2) o Tijeras (3)
     *
     * @return Devuelve la jugada que la IA usará contra el jugador.
     */
    public static int JugadaIA() {
        int Aleatorio = (int) (Math.random() * 3) + 1;
        return Aleatorio;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean GAMEOVER = false;

        System.out.println("PIEDRA PAPEL O TIJERAS");
        System.out.println("--------------------------------");

        // Todo el flujo de la partida debe ir DENTRO del bucle principal
        while (!GAMEOVER) {
            System.out.println("ESCOGE TU JUGADA");
            System.out.println("----");
            System.out.println("PIEDRA (1)");
            System.out.println("PAPEL (2)");
            System.out.println("TIJERAS (3)");
            System.out.print("RESPUESTA: ");
            
            int eleccionusuario = sc.nextInt();

            while (eleccionusuario < 1 || eleccionusuario > 3) {
                System.out.println("ENTRADA INVALIDA, INTENTE DE NUEVO");
                System.out.print("RESPUESTA: ");
                eleccionusuario = sc.nextInt();
            }
            
            sc.nextLine(); 

            int IA = JugadaIA();
            System.out.println("La IA eligió: " + IA);

          
            if (eleccionusuario == IA) {
                System.out.println("EMPATE!");
            } else if ((eleccionusuario == 1 && IA == 3) || 
                       (eleccionusuario == 2 && IA == 1) || 
                       (eleccionusuario == 3 && IA == 2)) {
                System.out.println("¡GANASTE!");
            } else {
                System.out.println("¡PERDISTE!");
            }


            String retry = "";
            while (!retry.equalsIgnoreCase("S") && !retry.equalsIgnoreCase("N")) {
                System.out.println("JUGAR OTRA VEZ? [S] o [N] ");
                retry = sc.nextLine();

                if (!retry.equalsIgnoreCase("S") && !retry.equalsIgnoreCase("N")) {
                    System.out.println("INVALIDO, INTENTA DE NUEVO.");
                }
            }

            if (retry.equalsIgnoreCase("N")) {
                GAMEOVER = true;
                System.out.println("¡Gracias por jugar!");
            }
            System.out.println("--------------------------------");
        }
        
    }
}