public class Ejercicio1 {
    public static void main(String[] args) {
                  //FizzBuzz
        for (int i = 1; i < 21; i++){  // Bucle que recorre los números del 1 al 20
            if (i % 3 == 0){  // Si el número es divisible solo entre 3
                System.out.println("Fizz");
            } else if (i % 5 == 0) {  // Si el número es divisible solo entre 5
                System.out.println("Buzz");

            } else if ((i % 3 == 0) & (i % 5 == 0) ) {  // Si el número es divisible entre 3 Y 5 al mismo tiempo
                System.out.println("FizzBuzz");

            }
            System.out.println(i);
        }

    }
}
