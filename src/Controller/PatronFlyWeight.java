package Controller;

import Extrinseco.CartelLuminoso;

/**
 * Esta es la clase principal que ejecuta el ejercicio 10 de la microclase
 * del dia de hoy: Patron FlyWeight.
 * 
 * @author Jose Cucanchon 20241020038
 * @author Juan Ruiz 20241020006
 */
public class PatronFlyWeight {

    /**
     * Este es el metodo principal que ejecuta el programa.
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creamos el cartel con "HELLO WORLD" como pide el ejercicio
        CartelLuminoso cartel = new CartelLuminoso("HELLO WORLD");

        // Mostrar estadísticas
        cartel.mostrarEstadisticas();

        // Encender el cartel
        cartel.encender();
    }

}
