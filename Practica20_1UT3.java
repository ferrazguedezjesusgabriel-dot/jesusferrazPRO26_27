/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package almacendeprogramas;

/**
 *
 * @author Jesus Ferraz
 */
public class Practica20_1UT3 {
    public static void main(String[] args) {
        String[] datos = {"10", "abc", "30", "40"};
        int sum = 0;
       
        for (String d : datos) {
            int n = 0;
            try{
                n = Integer.parseInt(d);
                System.out.println("Procesado: " + d);
                suma += n;
            }catch(Exception e){
                System.out.println("No se pudo procesar:" + d);
            }
        }
       
        System.out.println("Suma total: " + sum);
    }
}
