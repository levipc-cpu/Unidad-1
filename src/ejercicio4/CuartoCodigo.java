package ejercicio4;

import java.util.Scanner;

public class CuartoCodigo {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int cantPartidos = 0, cantGoles = 0, sumaGoles = 0;

		System.out.println("Ingrese cuantos partidos jugaste:");
		cantPartidos = entrada.nextInt();

		for (int i = 0; i <= cantPartidos; i++) {

			System.out.println("Ingrese la cantidad de goles que metiste en el partido " + i + ": ");
			cantGoles = entrada.nextInt();

			// acumuldor
			sumaGoles += cantGoles;
		}

		double promedio = (double) sumaGoles / (double) cantPartidos;
		System.out.println("Los goles totales son :" + sumaGoles);
		System.out.println("El promedio de goles es de" + promedio + " por partido");

	}

}

//Definir la cantidad de partidos: Pedir al usuario cuántos partidos jugó el jugador (esto definirá cuántas vueltas da el bucle).
//Carga de datos: Pedir la cantidad de goles en cada partido (Partido 1, Partido 2, etc.). 🔄
//Acumular: Ir sumando todos los goles ingresados en una variable (el acumulador).
//Mostrar el total: Al final, mostrar la cantidad total de goles.
//Cálculo del Promedio: Dividir el total de goles por la cantidad de partidos. 🧮