package org.example.ui;

import org.example.data.GestorDatos;
import org.example.model.CentroCultivo;

import java.util.List;

/**
 * Clase principal que ejecuta la aplicación {@code SalmonttApp}.
 * Se encarga de cargar los centros de cultivo desde un archivo txt,
 * mostrar todos los centros cargados,
 * filtrar y mostrar los centros que superen las 1500 toneladas producidas.
 *
 * @author Monica Figueroa
 * @version 1.0
 */
public class Main {

    /**
     * Método principal que se ejecuta al iniciar del programa.
     * Ejecuta la carga de datos, impresión general y filtrado.
     */
    public static void main() {
        //Instanciar al gestor de datos.
        GestorDatos gestor = new GestorDatos();
        //Cargar los centros..
        List<CentroCultivo> listaCentros = gestor.cargarCentros("src/main/resources/centros.txt");

        System.out.println("=== LISTADO COMPLETO DE CENTROS DE CULTIVO ===\n ");
        //Recorrer y mostrar todos los elementos.
        for (CentroCultivo c : listaCentros) {
            System.out.println(c);
        }

        System.out.println("\n===CENTROS CON PRODUCCION  > 1500 TONELADAS===");
        //Filtrar según condición y mostrar.
        for (CentroCultivo c : listaCentros) {
            if (c.getToneladasProducidas() > 1500) {
                System.out.println(c);

            }
        }


    }
}
