package CodigosIniciales;

import java.util.Scanner;

public class SegundoCodigo {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner (System.in);
		
		// Esto sirve para mostraralgo en pantalla
		System.out.println("Hola Mundo esto es mi Primer codigo en java");
		// Declarar variable y asignar por programar
		System.out.println("Ingrese su nombre: ");
		String nombre = entrada.next();	//para string next
		// Declarar variable entera y asignar por programa
		System.out.println("Ingrese su edad: ");
		int edad = entrada.nextInt();
		// Declarar variable flotante o double y asignar por programa
		System.out.println("Ingrese la altura: ");
		double altura = entrada.nextDouble();
		// Declarar variable char y asignar por programa
		System.out.println("Ingrese su genero");
		char genero = entrada.next().charAt(0);	
		//para char next().charAt(0);
			

		System.out.println("nombre:	" + nombre);
		System.out.println("edad: " + edad);
		System.out.println("altura: " + altura);
		System.out.println("genero: " + genero);
		
	}

}
