package ejemplos;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Boletín8 {
	public static void main(String[] args) {
		// ejercicio 17. 
		// Creamos la funcion leeLista que se puede usar en muchos otros ejercicios de este boletín
		/*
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
		*/
		
		//ejercicio16
		// usamos la función leeLista creada antes:
		Scanner entrada = new Scanner(System.in);
		ArrayList<Integer> lista = leeLista(entrada);
		System.out.print("Número a eliminar: ");
		int numero = entrada.nextInt();
		entrada.close();
		// En Java no existe una forma de saber cuantas veces aparece un elemento en un ArrayList
		// de forma directa como en Python. Podríamos hacerlo a través de otras clases, pero no vamos a verlo ahora
		// primer método: vemos si existe con contains y si es así lo borramos. Todo Dentro de un bucle
		int contador = 0;
		/*
		boolean existe = true;
		while(existe) {
			if(lista.contains(numero)) {
				contador++;
				lista.remove((Integer)numero);
			}
			else
				existe = false;
		}
		*/
		// segundo método con iterator
		Iterator<Integer> iterador = lista.iterator();		
		while (iterador.hasNext()) {
			int elemento = iterador.next();
			if(elemento == numero) {
				iterador.remove();
				contador++;
			}
		}	
		if(contador!=0) {
			System.out.printf("El número %d aparecía %d veces\n", numero, contador);
			String listatxt = lista.toString();
			listatxt = listatxt.substring(1, listatxt.length() - 1);
			System.out.println("Resultado: " + listatxt);
		}
		else
			System.out.printf("El número %d no aparecía en la lista", numero);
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
