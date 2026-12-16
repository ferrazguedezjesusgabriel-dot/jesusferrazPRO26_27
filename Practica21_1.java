/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Jesus Ferraz
 */
public class Practica21_1 {

static int emuladorTemperatura(String ciudad) {
        int min = 0, max = 0;
        switch (ciudad.toLowerCase()) {
            case "adeje":
                min = 17;
                max = 30;
                break;
            case "oslo":
                min = -15;
                max = 25;
                break;
            case "dubai":
                min = 15;
                max = 47;
                break;
            default:
                
                throw new IllegalArgumentException("Ciudad desconocida: " + ciudad);
        }
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    public static void main(String[] args) {
        String[] ciudades = {"Adeje", "Oslo", "Atlantida"};
        for (String c : ciudades) {
            try{
                System.out.println(c + " -> " + emuladorTemperatura(c) + " °C");
            }catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
           
        }
    }
    
}
