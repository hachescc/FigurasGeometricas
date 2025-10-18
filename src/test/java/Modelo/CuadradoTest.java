/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author user
 */
public class CuadradoTest {
    @Test
    public void testIntegracion_CuadradoUsaMetodoMoverDeRectangulo() {
        Cuadrado miCuadrado = new Cuadrado(new Punto(10, 20), 5);

        miCuadrado.mover(-10, "vertical");
        assertEquals(10.0, miCuadrado.vertice1.getX(), 0.001, "La X del vértice 1 no debe cambiar");
        assertEquals(10.0, miCuadrado.vertice1.getY(), 0.001, "La Y del vértice 1 debe ser 10");
        assertEquals(15.0, miCuadrado.vertice2.getX(), 0.001, "La X del vértice 2 no debe cambiar");
        assertEquals(15.0, miCuadrado.vertice2.getY(), 0.001, "La Y del vértice 2 debe ser 15");
    }
    
    @Test
    public void testConstructorCuadrado() {
        Punto inicio = new Punto(2, 3);
        double lado = 4;
       
        Cuadrado miCuadrado = new Cuadrado(inicio, lado);
        
        assertEquals(6.0, miCuadrado.vertice2.getX(), 0.001, "La X del segundo vértice no es correcta");
        assertEquals(7.0, miCuadrado.vertice2.getY(), 0.001, "La Y del segundo vértice no es correcta");
    }
}