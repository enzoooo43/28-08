public class Ejercicio4 {
    public static void main(String[] args) {

        // Bucle for que recorre los números del 1 al 10
        // i empieza en 1, se repite mientras i sea menor que 11,
        // y en cada iteración aumenta en 1 (i++).
        for (int i = 1; i < 11; i++){
            // Dentro del bucle se imprime la multiplicación de i por 5.
            // La expresión (i + " * 5 = " + i * 5) concatena texto con el resultado.
            // Ejemplo: cuando i = 1 → imprime "1 * 5 = 5"
            //          cuando i = 2 → imprime "2 * 5 = 10", etc.
            System.out.println(i + " * 5 = " + i * 5);
        }
    }
}
