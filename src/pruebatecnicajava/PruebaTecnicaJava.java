
package pruebatecnicajava;

import java.util.Scanner;

public class PruebaTecnicaJava {

    public static void main(String[] args) {
        
        System.out.println("=================================");
        System.out.println("    PRUEBA TÉCNICA JAVA ");
        System.out.println("=================================");
        System.out.println(" Candidato: JAY VILLARREAL BARCOS ");
        System.out.println("Fecha: " + java.time.LocalDate.now());
        System.out.println("=================================\n");
        
        // Ejecutar cada ejercicio
        ejercicio1();
        ejercicio2();
        ejercicio3();
        ejercicio4();
        ejercicio5();
        //Nivel Intermedio Básico
        ejercicio6();
        ejercicio7();
        ejercicio8();
        
        
        
        System.out.println("\n=================================");
        System.out.println("       FIN DE LA PRUEBA");
        System.out.println("=================================");
    }
    
    // 1. Imprimir números del 1 al 100 y marcar el 15
    public static void ejercicio1() {
        System.out.println("\n--- EJERCICIO 1 ---");
        System.out.println("Numeros del 1 al 100 (marcando el 15):\n");
        
        for (int i = 1; i <= 100; i++) {
            if (i == 15) {
                System.out.println("Aqui esta el # 15");
            } else {
                System.out.println(i);
            }
        }
    }
    
    // 2. Mostrar números impares entre 1 y 20
    public static void ejercicio2() {
        System.out.println("\n--- EJERCICIO 2 ---");
        System.out.println("Numeros impares del 1 al 20:\n");
        
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }
    }
    
    // 3. Múltiplos de 3, de 5 y de ambos
    public static void ejercicio3() {
        System.out.println("\n--- EJERCICIO 3 ---");
        System.out.println("Multiplos (probando del 1 al 20):\n");
        
        for (int i = 1; i <= 20; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("Numero " + i + ": por 3 y 5");
            } else if (i % 3 == 0) {
                System.out.println("Numero " + i + ": por 3");
            } else if (i % 5 == 0) {
                System.out.println("Numero " + i + ": por 5");
            }
        }
    }
    
    // 4. Contar cuántos números pares hay entre 1 y 50
    public static void ejercicio4() {
        System.out.println("\n--- EJERCICIO 4 ---");
        
        int contador = 0;
        for (int i = 1; i <= 50; i++) {
            if (i % 2 == 0) {
                contador++;
            }
        }
        
        System.out.println("Entre 1 y 50 hay " + contador + " numeros pares");
    }
    
    // 5. Validar un número ingresado
    public static void ejercicio5() {
        
        System.out.println("\n--- EJERCICIO 5 ---");
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa un numero: ");
        int numero = scanner.nextInt();
        
        if (numero > 10) {
            System.out.println("El numero " + numero + " es MAYOR que 10");
        } else if (numero < 10) {
            System.out.println("El numero " + numero + " es MENOR que 10");
        } else {
            System.out.println("El numero es IGUAL a 10");
        }
        
    }
    
    // 6. Invertir una palabra
    public static void ejercicio6() {
        System.out.println("\n--- EJERCICIO 6 ---");
        System.out.println("INVERTIR UNA PALABRA\n");
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa una palabra: ");
        String palabra = scanner.nextLine();
        
        String palabraInvertida = "";
        
        // Recorrer la palabra desde el final hasta el inicio
        for (int i = palabra.length() - 1; i >= 0; i--) {
            palabraInvertida += palabra.charAt(i);
        }
        
        System.out.println("Palabra original: " + palabra);
        System.out.println("Palabra invertida: " + palabraInvertida);
        
    }
    
    // 7. Encontrar el número mayor en un arreglo
    public static void ejercicio7() {
        System.out.println("\n--- EJERCICIO 7 ---");
        System.out.println("NUMERO MAYOR EN UN ARREGLO\n");
        
        // Arreglo fijo
        int[] numeros = {3, 5, 8, 10, 2};
        
        // Mostrar el arreglo
        System.out.print("Arreglo: [");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i]);
            if (i < numeros.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        
        // Encontrar el número mayor
        int mayor = numeros[0]; // Suponemos que el primero es el mayor
        
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }
        
        System.out.println("El numero mayor es: " + mayor);
    }
    
    // 8. Contar vocales en un texto
    public static void ejercicio8() {
        System.out.println("\n--- EJERCICIO 8 ---");
        System.out.println("CONTAR VOCALES EN UN TEXTO\n");
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa un texto: ");
        String texto = scanner.nextLine();
        
        // Convertir a minúsculas para facilitar la comparación
        texto = texto.toLowerCase();
        
        int contadorVocales = 0;
        
        // Recorrer cada carácter del texto
        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);
            
            // Verificar si es vocal
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                contadorVocales++;
            }
        }
        
        System.out.println("El texto tiene: " + contadorVocales + " vocal(es)");
    }
    
    
}
