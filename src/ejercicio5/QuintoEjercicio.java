package ejercicio5;

import java.util.Scanner;

public class QuintoEjercicio {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		int cuantosDias, tempMax = 0,temp = 0, sumatemp = 0;
		
		boolean esPrimerIngreso = true; 
		
		System.out.println("cuántos días se van a registrar: ");
		cuantosDias=entrada.nextInt();
		
		for (int i = 1; i <=cuantosDias; i++) {
			System.out.println("La temperatura maxima por dia:"+i);
			temp = entrada.nextInt();
			if (esPrimerIngreso) {
				 tempMax = temp; 
				 esPrimerIngreso = false;
			}
			if (temp > tempMax) {
				 tempMax = temp;
				
			}
			 sumatemp = sumatemp + temp;
		}
		
		double promedio = (double) sumatemp / (double) cuantosDias;
		System.out.println("Todas las temperaturas :" + sumatemp);
		System.out.println("Total de días:" + promedio );
		System.out.println("Temperatura maxima es: "+tempMax);
	}

}
//Definir el periodo: Pedir al usuario cuántos días se van a registrar (esto controla el límite del for).
//Carga de datos: Usar un bucle para solicitar la temperatura máxima de cada día. 🌡️
//Lógica de "La Máxima": A medida que se ingresan los datos, el programa debe comparar y guardar cuál fue la temperatura más alta de todas.
//Cálculo de Promedio: Sumar todas las temperaturas y dividirlas por el total de días.
