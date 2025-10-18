/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author user
 */
public class Cuadrado extends Rectangulo {

    public Cuadrado(Punto v1, double lado) {
        super("Cuadrado", v1, new Punto(v1.getX() + lado, v1.getY() + lado));
    }
    

    @Override
    public String toString() {
        return super.toString().replace("Rectángulo", "Cuadrado");
    }
}
