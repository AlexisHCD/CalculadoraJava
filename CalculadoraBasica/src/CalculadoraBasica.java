import java.util.Scanner;
import java.util.InputMismatchException;

public class CalculadoraBasica {
    
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            char continuar = 0;
            
            System.out.println("=== CALCULADORA BASICA ===");
            
            do {
                System.out.println("\nSelecciona una operacion:");
                System.out.println("1. Suma (+)");
                System.out.println("2. Resta (-)");
                System.out.println("3. Multiplicacion (*)");
                System.out.println("4. Division (/)");
                
                int opcion = leerEntero(scanner, "Ingresa tu opcion (1-4): ");
                
                if (opcion < 1 || opcion > 4) {
                    System.out.println("Opción invalida. Por favor selecciona 1-4.");
                    continue;
                }
                
                double num1 = leerNumero(scanner, "Ingresa el primer numero: ");
                double num2 = leerNumero(scanner, "Ingresa el segundo numero: ");
                
                double resultado = 0;
                
                switch (opcion) {
                    case 1 -> {
                        resultado = sumar(num1, num2);
                        System.out.printf("%.2f + %.2f = %.2f%n", num1, num2, resultado);
                    }
                    case 2 -> {
                        resultado = restar(num1, num2);
                        System.out.printf("%.2f - %.2f = %.2f%n", num1, num2, resultado);
                    }
                    case 3 -> {
                        resultado = multiplicar(num1, num2);
                        System.out.printf("%.2f * %.2f = %.2f%n", num1, num2, resultado);
                    }
                    case 4 -> {
                        if (num2 != 0) {
                            resultado = dividir(num1, num2);
                            System.out.printf("%.2f / %.2f = %.2f%n", num1, num2, resultado);
                        } else {
                            System.out.println("Error: No se puede dividir entre cero.");
                            continue;
                        }
                    }
                }

                System.out.println("Resultado: " + resultado);
                
                System.out.print("\nDeseas realizar otra operacion? (s/n): ");
                continuar = leerCaracter(scanner);
                
            } while (continuar == 's' || continuar == 'S');
            
            System.out.println("Gracias por usar la calculadora");
        }
    }
    
    // Método para leer un número entero con validación
    public static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor ingresa solo numeros enteros, no palabras.");
                scanner.nextLine(); // Limpiar el buffer
            }
        }
    }
    
    // Método para leer un número decimal con validación
    public static double leerNumero(Scanner scanner, String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor ingresa solo numeros, no palabras.");
                scanner.nextLine(); // Limpiar el buffer
            }
        }
    }
    
    // Método para leer un caracter con validación
    public static char leerCaracter(Scanner scanner) {
        while (true) {
            try {
                return scanner.next().charAt(0);
            } catch (Exception e) {
                System.out.println("Error: Ingresa solo un caracter (s/n).");
                scanner.nextLine(); // Limpiar el buffer
            }
        }
    }
    
    // Método para suma
    public static double sumar(double a, double b) {
        return a + b;
    }
    
    // Método para resta
    public static double restar(double a, double b) {
        return a - b;
    }
    
    // Método para multiplicación
    public static double multiplicar(double a, double b) {
        return a * b;
    }
    
    // Método para división
    public static double dividir(double a, double b) {
        return a / b;
    }
}
