package org.example.model;
/**
 * Clase {@code CentroCultivo} representa un Centro de cultivo de salmones
 * en el sistema {@code SalmonttApp}.
 * <p>
 * Almacena y manipula información leída desde un archivo txt.
 * <p>
 * Contiene información sobre su nombre, comuna y las toneladas producidas.
 *
 * @author Monica Figueroa
 * @version 1.0
 */
public class CentroCultivo {

    /**
     * Atributos
     */
    private String nombre;
    private String comuna;
    private double toneladasProducidas;

    /**
     * Constructor que inicializa todos los Centros de Cultivo.
     *
     * @param nombre Nombre del Centro de Cultivo.
     * @param comuna Comuna donde se encuentran los Centros.
     * @param toneladasProducidas Producción anual en toneladas.
     */
    public CentroCultivo(String nombre, String comuna, double toneladasProducidas) {
        this.nombre = nombre;
        this.comuna = comuna;
        this.toneladasProducidas = toneladasProducidas;
    }
    //Métodos de acceso getters y setters
    public String getNombre() {
        return nombre;
    }

    /**
     * Prueba de comentario javadoc.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public double getToneladasProducidas() {
        return toneladasProducidas;
    }

    public void setToneladasProducidas(double toneladasProducidas) {
        this.toneladasProducidas = toneladasProducidas;
    }

    /**
     * Muestra en consola la información de los Centros de Cultivo de forma legible.
     * @return texto con los datos del Centro.
     */
    @Override
    public String toString() {
        return  "Nombre: " + nombre + "\n" +
                "Comuna: " + comuna + "\n" +
                "Toneladas Producidas: " + toneladasProducidas + "\n" ;
    }
}