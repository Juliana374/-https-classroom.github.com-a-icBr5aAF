import java.util.Scanner;

/**

// ANALISIS

Descripcion: 

Se requiere desarrollar un programa en Java que construya el método +calcularMetabolismoBasal(int peso, int altura, int edad, String
sexo): int que reciba el peso (kg), la altura (cm), la edad (años) y el sexo ("hombre" o
"mujer") y devuelva el metabolismo basal estimado (entero, en calorías diarias).

Entradas: 
   -Peso (kg)
   -Altura (cm)
   -Edad 
   -Sexo (hombre o mujer)

Salidas:
    -Metabolismo basal hombre (peso en kg, altura en cm, Edad): Metabolismo basal final
    -Metabolismo basal mujer (peso en kg, altura en cm, Edad): Metabolismo basal final


     * Calcula la Tasa de Metabolismo Basal (TMB) de una persona.
     * 
     * @param peso El peso de la persona en kilogramos.
     * @param altura La altura de la persona en centímetros.
     * @param edad La edad de la persona en años.
     * @param sexo El sexo de la persona ("hombre" o "mujer").
     * @return METABOLISMO calculado como un entero.
     */

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // --- Calculadora de Metabolismo Basal ---
        System.out.println
        ("------ Calculadora Metabolismo Basal ------");
        System.out.println
        ("Ingrese los datos para conocer tu Metabolismo Basal.");
        
        System.out.print
        ("Ingrese peso en kg (entre 20 y 300): ");
        int peso = scanner.nextInt();
        
        System.out.print
        ("Ingrese altura en cm (entre 100 y 250): ");
        int altura = scanner.nextInt();
        
        System.out.print
        ("Ingrese edad en años (entre 5 y 120): ");
        int edad = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print
        ("Ingrese el sexo ('hombre' o 'mujer'): ");
        String sexo = scanner.nextLine();
        
        int METABOLISMO = calcularMetabolismoBasal(sexo, altura, edad, peso);
        System.out.println("Tu metabolismo basal es: " + METABOLISMO);

        System.out.println("--- Calculadora de Pago de Deuda ---");
        System.out.println("Ingresa los datos para calcular los meses para pagar una deuda.");
        
        System.out.print("Ingresa el monto de la deuda inicial: ");
        double deudaInicial = scanner.nextDouble();
        
        System.out.print("Ingresa la cantidad del pago mensual: ");
        double pagoMensual = scanner.nextDouble();
        
        System.out.print("Ingresa la tasa de interés mensual (ej. 0,015 para 1.5%): ");
        double tasaInteresMensual = scanner.nextDouble();
        
        int meses = calcularMesesParaPagarDeuda(deudaInicial, pagoMensual, tasaInteresMensual);
        System.out.println("Usted tardará " + meses + " meses en pagar su deuda.");

        scanner.close();
    }

    public static int calculo_Metabolismo_Basal(int peso, int altura, int edad, String sexo) {
        int METABOLISMO = 0;


        if (sexo.equalsIgnoreCase("hombre")) {
            METABOLISMO = (10 * peso) + (6 * altura) - (5 * edad) + 5;
        } else if (sexo.equalsIgnoreCase("mujer")) 
        

        {
            METABOLISMO = (10 * peso) + (6 * altura) - (5 * edad) - 161;
        }
        return METABOLISMO;
    }






    


    public static int calculo_pago_deuda(double deudaInicial, double pagoMensual, double tasaInteresMensual) {
        double deudaRestante = deudaInicial;
        int meses = 0;
        
        while (deudaRestante > 0) {
            meses++;
            if (pagoMensual > deudaRestante) {
                pagoMensual = deudaRestante;
            }
            
            deudaRestante = deudaRestante - pagoMensual;
            
            if (deudaRestante > 0) {
                deudaRestante = deudaRestante + (deudaRestante * tasaInteresMensual);
            }
        }
        return meses;
    }
}

/**
     * Calcula la cantidad de meses que tomará pagar una deuda con pagos mensuales e intereses.
     * @param deudaInicial La cantidad inicial de la deuda.
     * @param pagoMensual La cantidad del pago mensual.
     * @param tasaInteresMensual La tasa de interés mensual (por ejemplo, 0.015 para 1.5%).
     * @return La cantidad de meses que tomará pagar la deuda como un entero.
     */

/**
 
 * ----Respuestas a la sección teórica 
 * del taller de "Algoritmos y Programación I"-----
 

 * 3. Sobre las variables en Java:
 * - a) Una variable debe declararse con un tipo específico, como `int` o `String`. (si, Java es un lenguaje tipado, por lo que debe declararse siempre con que tipo de dato se va a trabajar).
 * - c) Las variables almacenan datos en memoria durante la ejecución del programa. (si, su característica principal es guardar los datos).
 
 * 4. ¿Cuál es el operador para comparar si dos valores son iguales en Java?
 * - b) ==
 
 * 5. Indique si las siguientes afirmaciones son verdaderas (V) o falsas (F):
 * - a) El método `main` es el punto de entrada de un programa Java. ( V )
 * - b) Un método `void` no devuelve ningún valor. ( V )
 
 * 6. ¿Cuál es la afirmación correcta sobre los bucles `for` en Java?
 * - R/ a) Los bucles for pueden inicializar una o más variables al inicio.
 
 * 7. En Java, ¿qué es un operador lógico y cuál es su función principal?
 * - R/ b) Un operador lógico se utiliza para la toma de decisiones, combinando o negando expresiones booleanas.
 
 */