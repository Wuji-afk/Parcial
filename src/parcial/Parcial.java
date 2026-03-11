/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parcial;

/**
 *
 * @author Asus
 */
public class Parcial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Vehiculo v1 = new Carro("Porsche 911 Gt3 RS", 296, 2);
        Vehiculo v2 = new Moto("Ducatti StreetFighter v4", 300, "Naked Deportiva");
        
        System.out.println("informacion del carro:");
        v1.mostrarInfo();
        
        System.out.println("\nInformacion de la moto:");
        v2.mostrarInfo();
        
        // uso de sobrecarga
        v1.acelerar();
        v1.acelerar(20);
        
        System.out.println("\nVelocidad despues de acelerar: " + v1.getVelocidad());
    }
    
}
