/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcial;

/**
 *
 * @author Asus
 */
public class Moto extends Vehiculo {
    private final String tipo;

    public Moto(String marca, int velocidad, String tipo) {
        super(marca, velocidad);
        this.tipo = tipo;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tipo: " + tipo);
    }

    @Override
    public void acelerar() {
        velocidad += 10;
    }

    @Override
    public void acelerar(int incremento) {
        velocidad += incremento;
    }
}
