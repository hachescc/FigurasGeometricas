/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;
import Modelo.Cuadrado;
import Modelo.Figura;
import Modelo.Punto;
import Modelo.Rectangulo;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author user juan.villegas_s
 */
public class FigurasGeometricas {

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public static void main(String[] args) {
        FigurasGeometricas vista = new FigurasGeometricas();

        Rectangulo miRectangulo = new Rectangulo("Rectángulo", new Punto(1, 1), new Punto(5, 4));
        Cuadrado miCuadrado = new Cuadrado(new Punto(0, 0), 3);

        List<Figura> misFiguras = new ArrayList<>();
        misFiguras.add(miRectangulo);
        misFiguras.add(miCuadrado);

        vista.mostrarMensaje("--- FIGURAS CREADAS ---");
        for (Figura fig : misFiguras) {
            vista.mostrarMensaje(fig.toString());
            vista.mostrarMensaje("--------------------");
        }
        

        vista.mostrarMensaje("\n--- PROBANDO METODOS ADICIONALES ---");
        
        vista.mostrarMensaje("Moviendo el rectángulo 3 unidades a la derecha...");
        miRectangulo.mover(3, "horizontal");
        vista.mostrarMensaje(miRectangulo.toString());
        vista.mostrarMensaje("--------------------");
        
        vista.mostrarMensaje("Cambiando la escala del cuadrado por un factor de 2...");
        miCuadrado.cambiarEscala(2.0, true);
        vista.mostrarMensaje(miCuadrado.toString());
        vista.mostrarMensaje("--------------------");
        
        Punto puntoDentro = new Punto(1, 1);
        Punto puntoFuera = new Punto(10, 10);
        vista.mostrarMensaje("¿El punto " + puntoDentro + " esta en el cuadrado? " + miCuadrado.estaDentro(puntoDentro));
        vista.mostrarMensaje("¿El punto " + puntoFuera + " esta en el cuadrado? " + miCuadrado.estaDentro(puntoFuera));
    }
}