/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcial;

/**
 *
 * @author Asus
 */
public class Carro extends Vehiculo {
    
    private int puertas;
    
    public Carro(String marca, int velocidad, int puertas) {
    super(marca, velocidad);
    this.puertas = puertas;
    }
    
    // Apartado de Polimorfismo
    
    @Override
    public void mostrarInfo() {
    super.mostrarInfo();
    System.out.println("Puertas: " + puertas);
    }
    
}
