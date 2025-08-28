public class Ejercicio3 {
    public static void main(String[] args) {
        // Declaración de tres variables enteras con valores fijos
        int x = 5;
        int y = 8;
        int z = 3;
        // Primer condición:
        // Compara si los tres números son iguales.
        // Si x es igual a y y además y es igual a z, entonces los tres son iguales.
        if(x == y & y == z){
            System.out.println("Los tres numeros son iguales:" );
            // Segunda condición:
            // Si la anterior no se cumple, se revisa si x es mayor que y y mayor que z.
            // En ese caso, x es el número mayor.
        } else if (x > y & x > z){
            System.out.println("El numero mayor es:" + x);
            // Tercera condición:
            // Si x no es el mayor, se verifica si y es mayor que x y mayor que z.
            // Entonces, y es el mayor.
        } else if (y > x & y > z){
            System.out.println("El numero mayor es:" + y);
            // Cuarta condición:
            // Si ninguna de las anteriores se cumple, se revisa si z es mayor que x y mayor que y.
            // Entonces, z es el mayor.
        } else if(z > x & z > y){
            System.out.println("El numero mayor es:" + z);
        }
    }
}
