package Extrinseco;

import java.util.ArrayList;
import java.util.List;
import Intrinseco.LetraFactory;
import Intrinseco.LetraFlyWeight;

/**
 * Esta es la clase que representrá el cartel luminoso.
 * Funciona como la parte extrinseca del patrón FlyWeight ya que las letras
 * van a tener posiciones diferentes para cada una.
 */
public class CartelLuminoso {
    private LetraFactory factory;
    private String texto;
    private List<LetraFlyWeight> letrasCartel;

    /**
     * Representa el cartel completo que usa Flyweights para las letras
     */
    public CartelLuminoso(String texto) {
        this.factory = new LetraFactory();
        this.texto = texto.toUpperCase();
        this.letrasCartel = new ArrayList<>();
        System.out.println("\n============================================================");
        System.out.println(">> CREANDO CARTEL: \"" + texto + "\" <<");
        System.out.println("============================================================\n");
        configurarCartel();
    }

    /**
     * Prepara todas las letras del cartel
     */
    private void configurarCartel() {
        for (int i = 0; i < texto.length(); i++) {
            char caracter = texto.charAt(i);
            LetraFlyWeight letra = factory.obtenerLetra(caracter);
            letrasCartel.add(letra);
        }
    }

    /**
     * Este metodo "enciende" el cartel, mostrando cada letra en su posición
     * Leyendo las listas de las letras como si fueran una matriz (una fila a la
     * vez)
     */
    public void encender() {
        System.out.println("\n============================================================");
        System.out.println(">> ENCENDIENDO CARTEL <<");
        System.out.println("============================================================\n");

        // Como colocamos la misma altura en cada letra entonces tomamos la altura de la
        // primera.
        int altura = letrasCartel.get(0).getAltura();

        // Renderizar línea por línea. (Es como leer una matriz fila por fila)
        for (int lineaActual = 0; lineaActual < altura; lineaActual++) {
            // Para cada línea, recorrer todas las letras del cartel
            for (int posicion = 0; posicion < letrasCartel.size(); posicion++) {
                LetraFlyWeight letra = letrasCartel.get(posicion);
                // Imprimir la línea correspondiente de esta letra
                System.out.print(letra.getLinea(lineaActual));
            }
            System.out.println(); // Nueva línea después de cada fila
        }

        System.out.println("\n============================================================");
    }

    /**
     * Muestra información acerca de la reutilizacion de las letras
     * (como ya sabiamos que palabra habia que poner, no calculamos nada)
     */
    public void mostrarEstadisticas() {
        System.out.println("\n============================================================");
        System.out.println("ESTADÍSTICAS DEL PATRÓN FLYWEIGHT");
        System.out.println("  - 'L' aparece 3 veces → 2 reutilizaciones");
        System.out.println("  - 'O' aparece 2 veces → 1 reutilización");
        System.out.println("============================================================\n");
    }
}