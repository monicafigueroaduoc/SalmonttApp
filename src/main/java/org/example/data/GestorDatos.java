package org.example.data;

import org.example.model.CentroCultivo;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * La clase {@code GestorDatos} se encarga de leer la información
 * desde un archivo .txt y transformarla en una lista de objetos {@link CentroCultivo}
 * Las líneas vacías o mal formateadas se ignoran.
 * <p>
 * @author Monica figueroa
 * @version 1.0
 */
public class GestorDatos {

    /**
     * Lee un archivo de texto plano y crea una lista
     * de objetos {@link CentroCultivo}.
     * Maneja internamente las excepciones de lectura.
     *
     * @param rutaArchivo Ruta al archivo .txt.
     * @return una lista de objetos CentroCultivo.
     */
    public List<CentroCultivo> cargarCentros(String rutaArchivo) {
        // Se crea la lista que almacenará los objetos.
        List<CentroCultivo> listaCentros = new ArrayList<>();

        //Se usa try-with resources para asegurar que el BufferedReader se cierre.
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            //Variable que almacena cada línea leída del archivo.
            String linea;

            //Lee el archivo línea por línea.
            while ((linea = br.readLine()) != null) {

                //Ignora líneas vacías.
                if (linea.trim().isEmpty()) continue;

                //Separa los datos con .split(";").
                String[] partes = linea.split(";");

                //Verifica que la línea tenga 3 partes.
                if (partes.length == 3) {
                    String nombre = partes[0].trim();
                    String comuna = partes[1].trim();
                    if (nombre.isEmpty() || comuna.isEmpty()) continue;
                    try {
                        //Convierte la tercera parte a double porque representa toneladas producidas.
                        double toneladasProducidas = Double.parseDouble(partes[2].trim());

                        //Se crean objetos con estas partes.
                        CentroCultivo centro = new CentroCultivo(nombre, comuna, toneladasProducidas);
                        //Se agrega el objeto a la lista.
                        listaCentros.add(centro);
                    } catch (NumberFormatException e) {
                        //Este bloque maneja el error al convertir texto a número (double).
                        System.err.println("Error en el formato de toneladas producidas: " + linea);
                    }

                }
            }

        } catch (IOException e) {
            //Este bloque maneja el error si surge un problema al leer el archivo.
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }


        return listaCentros;
    }
}
