public class Ejercicio5 {
    public static void main(String[] args) {
        // Bucle for que recorre los números del 1 al 50
        // i empieza en 1 y en cada vuelta aumenta en 1 hasta llegar a 50.
        for (int i = 1; i <= 50; i++) {
            // Condición: revisa si el número es par
            // Para eso usa el operador % (módulo), que da el residuo de la división.
            // Si i % 2 == 0, significa que el número se divide exactamente entre 2,
            // por lo tanto es par.
            if (i % 2 == 0) {
                // Si la condición se cumple, imprime el número en la misma línea,
                // seguido de un espacio (" "), en vez de dar un salto de línea.
                System.out.print(i + " ");
            }
        }
    }
}
