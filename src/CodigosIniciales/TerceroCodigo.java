package CodigosIniciales;

import java.util.Scanner;

public class TerceroCodigo {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
	
		int regisPuntaje, opciones1, maxPuntaje = 0;
		System.out.println("Bienvenido");
		while (true) {

			System.out.println("1-Registrar puntaje 📥");
			System.out.println("2-Mostrar mejor puntaje 👑");
			System.out.println("3-Salir 🚪");
			System.out.println("Elija unas de las opciones entre 1 a 3 :");
			opciones1 = entrada.nextInt();
		
			switch (opciones1) {
			case 1:
				System.out.println("Registre su puntos por favor:");
				regisPuntaje = entrada.nextInt();
				if (regisPuntaje > maxPuntaje) {
					maxPuntaje = regisPuntaje;
				}
				break;

			case 2:
				System.out.println("Su mejor puntaje es:  " + maxPuntaje);
				break;
			case 3:
				System.out.println("Saliste del programa");
				return;
			default:
				System.out.println("Opcion invalida");
				break;
			}

		}
	}
}
