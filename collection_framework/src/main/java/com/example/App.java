package com.example;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;


/**
 * El framework de colecciones:
 * 
 * https://docs.oracle.com/javase/tutorial/collections/index.html
 */
public class App {
    public static void main(String[] args) {
    
    	/*Coleccion de numeros enteros, a partir de un array*/
    	
    	Integer[] arrayNumerosEnteros = {1, 2, 3, 4, 5};
    	
    	List<Integer> numerosEnteros = Arrays.asList(arrayNumerosEnteros);
    	
    	/*Una coleccion obtenida directamente, a partir de un array es una coleccion
    	 * de tamaño fijo, es decir, que no se le puede agregar ni eliminar elementos
    	 * pero si se puede modificar los elementos, porque de lo contrario seria inmutable*/
    	
    	//numerosEnteros.add(6);
    	
    	/*Ejemplo de creacion de lista de (coleccion) utilizando el metodo add(), que es
    	 * polimorfico, para agregar elementos a la lista*/
    	
    	// var realmente es List<Persona>
    	var personas = new ArrayList<Persona>();
    	
    	personas.add(
    	  Persona.builder()
    			.nombre("Duglas")
    			.primerApellido("Tayron")
    			.segundoApellido("Gonzales")
    			.fechaDeNacimiento(LocalDate.of(1995, Month.JANUARY, 20))
    			.genero(Genero.HOMBRE)
    			.build()
    		);
    	
    	personas.add(
    	 Persona.builder()
    			.nombre("Carolina")
    			.primerApellido("Garzon")
    			.segundoApellido("Becerra")
    			.fechaDeNacimiento(LocalDate.of(2000, Month.OCTOBER, 10))
    			.genero(Genero.MUJER)
    			.build()
    		);
    	
    	personas.add( 
    	 Persona.builder()
    			.nombre("Maria")
    			.primerApellido("Garzon")
    			.segundoApellido("Gonzales")
    			.fechaDeNacimiento(LocalDate.of(2005, Month.DECEMBER, 14))
    			.genero(Genero.MUJER)
    			.build()
    		);
    	
    	personas.add(
    	 Persona.builder()
    			.nombre("Jeronimo")
    			.primerApellido("Arenal")
    			.segundoApellido("Gomez")
    			.fechaDeNacimiento(LocalDate.of(1989, Month.MAY, 22))
    			.genero(Genero.HOMBRE)
    			.build()
    		);
    	
    	/*La lista resultante, personas, no es de tamaño fijo, porue no se ha obtenido
    	 * a partir de un array, por lo cual le puedo agregar o eliminar elementos cuando 
    	 * quiera*/
    	
    	
    	System.out.println(personas);
    	
    	/* Taversing collections
    	 * 
    	 * En primer lugar:
    	 * 
    	 * https://docs.oracle.com/javase/tutorial/collections/interfaces/collection.html
    	 * 
    	 * En segundo lugar:
    	 * 
    	 * ver el documento Arrays, Generics and collection framework
    	 * 
    	 * Existen 3 formas de recorrer una coleccion, de las cuales solamente una 
    	 * permite eliminar elementos de una coleccion a la vez que se recorre:
    	 * 
    	 * 1: Utilizando un iterador, es decir, interfaz Iterator<E>, que es la unica
    	 * forma de eliminar un elemento de la coleccion a la misma vez que se recorre.
    	 * 
    	 * 2: Utilizando una sentencia for mejorada
    	 * 
    	 * 3: (La variante sugerida, la mejor) Utilizando operaciones de agregado, es decir:
    	 * Programacion funcional, metodos de la clase stream, metodos por referencia
    	 * y operaciones lambda*/
    	
    	
    	/* Variante 1: de recorrer/iterar sobre una coleccion, es decir, utilizando un
    	 * iterator, a modo de ejemplo, vamos a recorrer la coleccion de persona y
    	 * eliminar las personas del genero HOMBRE */
    	
    	System.out.println("--------Listado original de personas--------");
    	System.out.println(personas);
    	
//    	Iterator<Persona> it = personas.iterator();
//    	
//    	while (it.hasNext()) {
//    		if (it.next().genero().equals(Genero.HOMBRE)) {
//    			it.remove();
//    		}
//    	}
    	
    	
//    	System.out.println("---Listado resultante luego de eliminar las personas del genero HOMBRE---");
//    	System.out.println(personas);
    	
    	/*Ejercicio #1 
    	 * Utilizando un iterator, eliminar un listado de personas, aquella que sean
    	 * del genero HOMBRE y el nombre tenga mas 6 caracteres
    	 * 
    	 * para la solucion hacer un commit del estado actual, y posteriormente
    	 * eliminar o comentar el codigo del uso del iterador anterior, para tener la lista
    	 * de personas original */
    	
    	System.out.println("---Listado resultante luego de eliminar las personas del genero hombre"
				+ " y que cuyo nombre tengan mas de 6 caracteres---");
    	
    	Iterator<Persona> it = personas.iterator();
    	
    		while (it.hasNext()) {
    			Persona p = it.next();
    			
    			if (p.genero().equals(Genero.HOMBRE) && p.nombre().length() == 6) {
    				it.remove();
    		
    			}
    		}
    		System.out.println(personas);
    }
}









