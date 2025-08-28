public class Ejercicio6 {

            public static void main(String[] args) {
                // Declaración de la variable "nota"
                // En este caso, la nota tiene el valor 5
                int nota = 5;
                // Estructura switch:
                // Evalúa el valor de la variable "nota"
                switch (nota) {
                    // Si nota es 7, se ejecuta este bloque
                    case 7:
                        System.out.println("Excelente");
                        break; // termina aquí para no ejecutar otros casos
                    // Si nota es 6
                    case 6:
                        System.out.println("Muy bien");
                        break;
                    // Si nota es 5
                    case 5:
                        System.out.println("Bien");
                        break;
                    // Si nota es 4
                    case 4:
                        System.out.println("Suficiente");
                        break;
                    // Si nota es 3
                    case 3:
                        System.out.println("Insuficiente");
                        break;
                    // Si nota es 2
                    case 2:
                        System.out.println("Insuficiente");
                        break;
                    // Si nota es 1
                    case 1:
                        System.out.println("Insuficiente");
                        break;
                    // Default:
                    // Si la variable no coincide con ninguno de los casos anteriores,
                    // se ejecuta este bloque por defecto.
                    default:
                        System.out.println("Nota fuera de rango (1-7)");
                }
            }
        }