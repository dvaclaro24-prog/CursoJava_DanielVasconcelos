import java.util.Scanner;

public class Ahorcado {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String palabraSecreta = "inteligencia";
        int intentosMaximos = 10;
        int intentos = 0;
        boolean palabraAdivinada = false;

        char[] letrasAdivinadas = new char[palabraSecreta.length()];

        // Inicializar con guiones bajos
        for (int i = 0; i < letrasAdivinadas.length; i++) {
            letrasAdivinadas[i] = '_';
        }

        // Mostrar estado inicial
        System.out.print("Palabra: ");
        for (char c : letrasAdivinadas) {
            System.out.print(c + " ");
        }

        // ✅ Debe ser mientras NO esté adivinada
        while (!palabraAdivinada && intentos < intentosMaximos) {
            System.out.println("\n\nIntroduce una letra, por favor: ");
            char letra = Character.toLowerCase(scanner.next().charAt(0));

            boolean letraCorrecta = false;

            // Revisar letra
            for (int i = 0; i < palabraSecreta.length(); i++) {
                if (palabraSecreta.charAt(i) == letra) {
                    letrasAdivinadas[i] = letra;
                    letraCorrecta = true;
                }
            }

            // Si falló, sube intentos
            if (!letraCorrecta) {
                intentos++;
                System.out.println("¡Incorrecto! Te quedan " + (intentosMaximos - intentos) + " intentos.");
            } else {
                System.out.println("¡Bien! La letra está en la palabra.");
            }

            // Mostrar progreso
            System.out.print("Palabra: ");
            for (char c : letrasAdivinadas) {
                System.out.print(c + " ");
            }

            // Verificar si ya adivinó
            if (String.valueOf(letrasAdivinadas).equals(palabraSecreta)) {
                palabraAdivinada = true;
                System.out.println("\n¡Felicidades! Has adivinado la palabra: " + palabraSecreta);
            }
        }

        // Si salió por intentos
        if (!palabraAdivinada) {
            System.out.println("\nNo te quedan más intentos. GAME OVER.");
            System.out.println("La palabra era: " + palabraSecreta);
        }

        scanner.close();
    }
}
