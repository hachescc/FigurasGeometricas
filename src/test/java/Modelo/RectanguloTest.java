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
public class RectanguloTest {
    
    @Test
    public void testCalcularArea() {
        Punto v1 = new Punto(0, 0);
        Punto v2 = new Punto(10, 5);
        Rectangulo rect = new Rectangulo("Test Area", v1, v2);
        double areaEsperada = 50.0;
        
        double areaCalculada = rect.calcularArea();
        assertEquals(areaEsperada, areaCalculada, 0.001);
    }
    

    @Test
    public void testEstaDentro() {

        Rectangulo rect = new Rectangulo("Test", new Punto(0, 0), new Punto(10, 10));
        Punto puntoQueEstaDentro = new Punto(5, 5);
        Punto puntoQueEstaFuera = new Punto(11, 5);
    
        assertTrue(rect.estaDentro(puntoQueEstaDentro), "El punto (5,5) debería estar dentro");
    
        assertFalse(rect.estaDentro(puntoQueEstaFuera), "El punto (11,5) debería estar fuera");
    }
}
