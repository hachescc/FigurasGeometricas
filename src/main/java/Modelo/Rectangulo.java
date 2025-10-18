/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author user
 */
public class Rectangulo extends Figura {
    protected Punto vertice1;
    protected Punto vertice2;

    public Rectangulo(String nombre, Punto v1, Punto v2) {
        super(nombre);
        this.vertice1 = v1;
        this.vertice2 = v2;
    }

    public Punto getVertice1() { return vertice1; }
    public Punto getVertice2() { return vertice2; }

    @Override
    public double calcularArea() {
        double base = Math.abs(vertice1.getX() - vertice2.getX());
        double altura = Math.abs(vertice1.getY() - vertice2.getY());
        return base * altura;
    }

    public boolean estaDentro(Punto p) {
        double minX = Math.min(vertice1.getX(), vertice2.getX());
        double maxX = Math.max(vertice1.getX(), vertice2.getX());
        double minY = Math.min(vertice1.getY(), vertice2.getY());
        double maxY = Math.max(vertice1.getY(), vertice2.getY());
        
        return p.getX() >= minX && p.getX() <= maxX && p.getY() >= minY && p.getY() <= maxY;
    }
    

    public void mover(int unidades, String direccion) {
        if (direccion.equalsIgnoreCase("horizontal")) {
            vertice1.setX(vertice1.getX() + unidades);
            vertice2.setX(vertice2.getX() + unidades);
        } else if (direccion.equalsIgnoreCase("vertical")) {
            vertice1.setY(vertice1.getY() + unidades);
            vertice2.setY(vertice2.getY() + unidades);
        }
    }
    

    public void cambiarEscala(double factor) {
        double nuevaAncho = (vertice2.getX() - vertice1.getX()) * factor;
        double nuevaAltura = (vertice2.getY() - vertice1.getY()) * factor;
        vertice2.setX(vertice1.getX() + nuevaAncho);
        vertice2.setY(vertice1.getY() + nuevaAltura);
    }
    
    public boolean cambiarEscala(double factor, boolean conValidacion) {
        if (conValidacion) {
            if (factor > 0) {
                cambiarEscala(factor);
                return true;
            } else {
                return false;
            }
        }
        cambiarEscala(factor);
        return true;
    }
    
    @Override
    public String toString() {
        return super.toString() + 
               "\n  Vértice 1: " + vertice1.toString() +
               "\n  Vértice 2: " + vertice2.toString() +
               "\n  Área: " + calcularArea();
    }
}
