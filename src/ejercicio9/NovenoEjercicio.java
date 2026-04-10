package ejercicio9;

import java.util.Scanner;

public class NovenoEjercicio {
	static String nombre;
	static Scanner entrada = new Scanner(System.in);
	public static int opcion = 0;
	private static int maxpuntaje;
	private static int registrarpuntaje;

	public static void main(String[] args) {
		mostrarMenu();
		while (true ) {
		switch (opcion) {
		case 1:
			registrarPuntaje();
			break;
		case 2:
			mostrarMejorPuntaje();
			break;
		case 3:
			Salir(args);
			return;
		default:
			System.out.println("Opcion invalida");
			break;
		}mostrarMenu();
		
		}
	}

	private static void mostrarMenu() {
		System.out.println("============MENU=============");
		System.out.println("1-Registrar los puntajes ganados: ");
		System.out.println("2-Mostrar mejor puntajes: ");
		System.out.println("3-Salir: ");
		System.out.println("Elija unas de las opciones entre 1 a 3 :");
		opcion = entrada.nextInt();
		if (opcion > 3) {
			System.out.println("Lo siento no se puede ingresar numero mayor a 3 ");
			opcion = entrada.nextInt();
		}
		if (opcion < 0) {
			System.out.println("Lo siento no se puede ingresar numero menor a 3");
			opcion = entrada.nextInt();
		}
	}

	private static void registrarPuntaje() {
		System.out.println("Registre su puntos por favor:");
		registrarpuntaje = entrada.nextInt();
		validarIngreso();
		if (registrarpuntaje > maxpuntaje) {
			maxpuntaje = registrarpuntaje;
		}

	}

	private static void mostrarMejorPuntaje() {
		System.out.println("Su mejor puntaje es:  " + maxpuntaje + "puntaje");

	}

	private static void validarIngreso() {
		while (registrarpuntaje < 0 || registrarpuntaje > 500) {
			System.err.println("Error: Cantidad no válida. Ingrese un valor entre 0 y 500:");
			registrarpuntaje = entrada.nextInt();
		}
	}

	private static void Salir(String[] args) {
		System.out.println("SALISTE DEL PROGRAMA");
	}

}
