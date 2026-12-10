package ejemplos;

import java.util.ArrayList;
import java.util.Scanner;

public class Boletín8 {
	public static void main(String[] args) {
		// ejercicio 17. 
		// Creamos la funcion leeLista que se puede usar en muchos otros ejercicios de este boletín
		Scanner entrada = new Scanner(System.in);
		ArrayList<Integer> lista = leeLista(entrada);
		System.out.print("Posición: ");
		int posicion = entrada.nextInt();
		System.out.print("Número: ");
		int numero = entrada.nextInt();
		entrada.close();
		if (posicion < 1 || posicion > lista.size() + 1)
			System.out.println("Posicion no válida");
		else
			lista.add(posicion - 1, numero);
		// Vamos a dar la salida tal y como nos la piden
		// primero convertimos la lista en String
		String listatxt = lista.toString();
		// Y ahora tenemos dos formas de obtener la salida deseada. 
		// La primera, mediante replaces (comentados)
		// listatxt = listatxt.replace("[","" );
		// listatxt = listatxt.replace("]","" );
		// La otra, a continuación, extrañendo una substring
		listatxt = listatxt.substring(1, listatxt.length() - 1);
		System.out.println("Lista: " + listatxt);
	}

	public static ArrayList<Integer> leeLista(Scanner entrada) {
		System.out.print("Introduce una serie de números: ");
		String texto = entrada.nextLine();
		String[] numeros = texto.split(", ");
		ArrayList<Integer> lista = new ArrayList<>();
		for (String n : numeros)
			lista.add(Integer.parseInt(n));
		return lista;
	}
}
