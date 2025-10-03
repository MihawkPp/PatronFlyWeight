package Intrinseco;

import java.util.HashMap;
import java.util.Map;

/**
 * Esta es la clase que tiene las "instrucciones" para crear cada letra
 * Tambien cuenta como parte intrinseca del patron ya que todas las letras
 * se puede decir que se crean a traves de los mismos metodos.
 */
public class LetraFactory {
    private Map<Character, LetraFlyWeight> letras;

    /**
     * Constructor de la Clase LetraFactory
     * Inicializa el mapa de letras
     */
    public LetraFactory() {
        this.letras = new HashMap<>();
    }

    /**
     * Retorna un Flyweight existente o crea uno nuevo si no existe
     * 
     * @param letra la letra a obtener
     * @return el Flyweight correspondiente
     */
    public LetraFlyWeight obtenerLetra(char letra) {
        letra = Character.toUpperCase(letra);

        if (!letras.containsKey(letra)) {
            // Crear el Flyweight cuando se necesite por primera vez
            String[] diseño = obtenerDiseño(letra);
            letras.put(letra, new LetraFlyWeight(letra, diseño));
        } else if (letra != ' ') {
            System.out.println("Reutilizando Flyweight para '" + letra + "'");
        }
        return letras.get(letra);
    }

    private String[] obtenerDiseño(char caracter) {
        // Retorna el diseño según el carácter
        switch (caracter) {
            case 'H':
                return new String[] {
                        " _    _ ",
                        "| |  | |",
                        "| |__| |",
                        "|  __  |",
                        "|_|  |_|"
                };
            case 'E':
                return new String[] {
                        " _____ ",
                        "|  ___|",
                        "| |___ ",
                        "|  ___|",
                        "|_____|"
                };
            case 'L':
                return new String[] {
                        " _     ",
                        "| |    ",
                        "| |    ",
                        "| |___ ",
                        "|_____|"
                };
            case 'O':
                return new String[] {
                        " _____ ",
                        "|  _  |",
                        "| | | |",
                        "| |_| |",
                        "|_____|"
                };
            case 'W':
                return new String[] {
                        " _    _ ",
                        "| |  | |",
                        "| |  | |",
                        "| |/\\| |",
                        "|_|  |_|"
                };
            case 'R':
                return new String[] {
                        " _____ ",
                        "|  _  |",
                        "| |_| |",
                        "|    | ",
                        "|_|\\ _\\"
                };
            case 'D':
                return new String[] {
                        " _____ ",
                        "|  _  \\",
                        "| | |  |",
                        "| |_|  |",
                        "|_____/"
                };
            case ' ':
                return new String[] {
                        "   ",
                        "   ",
                        "   ",
                        "   ",
                        "   "
                };
            default:
                return new String[] { "   ", "   ", "   ", "   ", "   " };
        }
    }
}
