package Intrinseco;

/**
 * Esta es la clase que representa como tal la estructura de cada letra
 * que será compartida segun el patrón Flyweight.
 * Es a su vez la parte intrinseca del patrón.
 */
public class LetraFlyWeight {
    private final char letra;
    private final String[] lineas;

    public LetraFlyWeight(char letra, String[] lineas) {
        this.letra = letra;
        this.lineas = lineas;
        System.out.println("Creando letra: '" + letra + "'");
    }

    public String getLinea(int numeroLinea) {
        if (numeroLinea >= 0 && numeroLinea < lineas.length) {
            return lineas[numeroLinea];
        }
        return "";
    }

    public int getAltura() {
        return lineas.length;
    }

    public char getLetra() {
        return letra;
    }

}
