package com.example;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.OptionalDouble;
import java.util.function.Predicate;
import java.util.stream.Stream;

import jdk.incubator.vector.VectorOperators.Test;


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
    			.salario(3500.50)
    			.build()
    		);
    	
    	personas.add(
    	 Persona.builder()
    			.nombre("Carolina")
    			.primerApellido("Garzon")
    			.segundoApellido("Becerra")
    			.fechaDeNacimiento(LocalDate.of(2000, Month.OCTOBER, 10))
    			.genero(Genero.MUJER)
    			.salario(3600.45)
    			.build()
    		);
    	
    	personas.add( 
    	 Persona.builder()
    			.nombre("Maria")
    			.primerApellido("Garzon")
    			.segundoApellido("Becerra")
    			.fechaDeNacimiento(LocalDate.of(2005, Month.DECEMBER, 14))
    			.genero(Genero.MUJER)
    			.salario(3650.30)
    			.build()
    		);
    	
    	personas.add(
    	 Persona.builder()
    			.nombre("Jeronimo")
    			.primerApellido("Arenal")
    			.segundoApellido("Gomez")
    			.fechaDeNacimiento(LocalDate.of(1989, Month.MAY, 22))
    			.genero(Genero.HOMBRE)
    			.salario(4200.25)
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
    	 * y expresiones lambda*/
    	
    	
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
    	
//    	System.out.println("---Listado resultante luego de eliminar las personas del genero hombre"
//				+ " y que cuyo nombre tengan mas de 6 caracteres---");
//    	
//    	Iterator<Persona> it = personas.iterator();
//    	
//    		while (it.hasNext()) {
//    			Persona p = it.next();
//    			
//    			if (p.genero().equals(Genero.HOMBRE) && p.nombre().length() == 6) {
//    				it.remove();
//    		
//    			}
//    		}
//    		System.out.println(personas);
    		
    		//variable #2
    		/* de Iterar o recorrer una coleccion, utilizando una sentencia for mejorada
    		 * 
    		 * A modo de ejemplo, intentemos recorrer la lista de personas y eliminar las
    		 * personas del genero mujer, para comprobar que no es posinble eliminar
    		 * un elemento de la coleccion mientras se recorre utilizando un for mejorado*/
    		
//    		for (var p: personas) {
//    			
//    			if(p.genero().equals(Genero.MUJER))
//    				personas.remove(p);
//    		}
    		
    		
    		
    		
    		/*OPERACONES DE AGREGADO PARA RECORRER LAS COLECCIONES
    		 * 
    		 * https://docs.oracle.com/javase/tutorial/collections/interfaces/collection.html
    		 * 
    		 * Ejemplo: Calcular el salario promedio de las personas del genero
    		 * 
    		 * Las operaciones de agregado implican conevertir la coleccion en un flujo
    		 * (stream) de elementos qque a circular por una tuberia imaginaria o pipeline,
    		 * por tuberia o pipelinese entiende una secuencia de metodos de la clase stream, 
    		 * es decir, una secuencia de operaciones de agregado, es decir, metodos que para 
    		 * obtener un resultado agrupan elementos del flujo.
    		 * 
    		 * Una tuberia o pipeline, tiene un origen que puede un array, un a coleccion, un socket,
    		 * un fichero, una consultade base de datos, etc, tambien la tuberia tiene una o
    		 * muchas operaciones intermedias y una SOLA operacion terminal.
    		 * 
    		 * Lo primero es utilizar el metodo stream, que tambien podria ser parallelstream(),
    		 * para convertir la coleccion en un flujo de elementos del mismo tipo de la coleccion 
    		 * 
    		 * A  partir de tener un flujo de elementos entran a funcionar los metodos de la clase
    		 * stream, operaciones intermedias, como podria ser el metodo filter, para permitir que 
    		 * solamente circule al proximo nivel de la tuberia las personas del genero mujer
    		 * 
    		 * Predicate es una interfaz funcional, es decir, un tipo de interfaz que puede tener
    		 * metodos por defecto, que tienen, cuerpo, metodos estaticos, etcc...  pero SOLAMENTE
    		 * un METOD ABSTRACTO. Un predicate es una condicion que tiene que cumplir un elemento
    		 * que circula por la tuberia o pipeline.*/
    		
    		//Stream<Persona> flujoDePersona = personas.stream();
    		
//    		Filtro filtro = new Filtro();
//    		
//    		personas.stream().filter(filtro);
    		
    		//personas.stream().filter(new Filtro());
    		
    		/* El codigo hasta este momento se consideraria una total exageracion, tener que
    		 * crear una clase externa solamente para implementar la interfaz funcional predicate.
    		 * 
    		 * Por lo cual un enfoque mas eficiente seria crear una clase en el mismo sitio donde 
    		 * se va a instanciar el objeto, es decir, juan palomo yo lo guiso yo me lo como, y 
    		 * aqui entan las clase anonimas
    		 * 
    		 * ¿que es una clase anonima?
    		 * 
    		 * Es , en primer lugar, una clase que no tiene nombre, por lo cual una vez que se declara
    		 * no podria ser utilizada para distanciar un objeto, es decir, una clase anonima es una 
    		 * expresion que vista con buenos ojos parece una clase, pero no tiene nombre
    		 * 
    		 * Se puede utilizar una clase anonima para instanciar un objeto a partir de una 
    		 * interfaz, pero tambien a partir de una clase abstracta
    		 * 
    		 * */
    		
    		personas.stream().filter(new Predicate<Persona>() {

				@Override
				public boolean test(Persona persona) {
					// TODO Auto-generated method stub
					return persona.genero().equals(Genero.MUJER);
				}    		
			});
    		/*El uso de la clase anonima, o mejor dicho, la expresion de clase anonima es mucho mejor que
    		 * implementacion que la clase filtro, pero todavi continua siendo una exageracion, si no se
    		 * van a delcarar varables adicionales, ni se va a implementar otra cosa que no sea el metodo
    		 * abstracto de la interfaz funcinal Predicate.
    		 * 
    		 * Y se hace luz, y aparecen las EXPRESIONES LAMDA
    		 * 
    		 * ¿que es una expresion lambda?
    		 * 
    		 * Una expresion lambda hay que verla como un "metodo anonimo", por lo general se utilizan para
    		 * implementar los metodos de la interfaces funcionales
    		 * 
    		 * Concretamente para el ejemplo que estamos desarollando ahora, vamos a centrarnos en el 
    		 * metodo test
    		 * 
    		 * NOTA IMPORTANTE SOBRE LA LAMBDA Y LAS CLASES ANONIMAS!!!
    		 * 
    		 *  Tanto las clases anonimas como las expresiones lambda solamente se puede relacionar con 
    		 *  variables locales (declaradas dentro de metodos) que sean explicitamente final o 
    		 *  effectively final (en efecto, final)
    		 * */
    		
    		//final int x = 4;
    		
    		//effectively final implica que se le ha asignado un valor y posteriormente no
    		//se la ha asignado otro
    		
    		//int x = 7;
    		
    		
    		//En el codigo siguiente, el metodo average() de la clase stream devuelve un 
    		//opcional, ¿que es el tipo opcional?
    		// es un tipo de datos que surgio posteriormente a java 8, y es para proteger
    		//el codigo del peligroso NullPointerExpert, porque el opcional hay que verlo 
    		//como una caja donde puede venir el valor esperado o un null, y no habria 
    		//problema porque podemos comprobar que hay en la cajita antes de extraer el valor
    		
    		OptionalDouble optionalDeSalarioPromedio = personas.stream()
    			.filter(p -> p.genero().equals(Genero.MUJER))
    			.mapToDouble(p -> p.salario())
    			.average();
    		
    		double salarioMedio = 0.0;
    		
    		//Del optional de salario podemos extraer
    		
    		if (optionalDeSalarioPromedio.isPresent()) {
    			salarioMedio = optionalDeSalarioPromedio.getAsDouble();
    		}
    		
    		// Otra variante de extraer el promedio del opcional de salario medio
    		
    		double SalarioPromedio = personas.stream()
    				.filter(p -> p.genero().equals(Genero.MUJER))
    				.mapToDouble(p -> p.salario())
    				.average().orElse(0);
    		
    		/*Metodo por referencia
    		 * 
    		 * si la expresion lambda lo unico que va a hacer es invocar al metodo
    		 * que realiza el trabajp, es mas eficiente pasar por referencia, la direccion 
    		 * de dicho metodo para que realice el trabajo
    		 * 
    		 * por ejemplo, en el metodo mapToDouble, la expresion lambda lo unico que hace
    		 * es invocar al metodo que recupera el salario, en este caso, en lugar de utilizar
    		 * una lambda es mas eficiente pasar por referencia el propio metodo que
    		 * recupera el salario.*/
    		
    		double salarioPromedio2 = personas.stream()
    				.filter(p -> p.genero().equals(Genero.MUJER))
    				.mapToDouble(Persona::salario)
    				.average().orElse(0);
    		
    		/*¿La siguiente seria una expresion lambda valida?
    		 * 
    		 * () ->
    		 * 
    		 * Rta. SI
    		 * 
    		 * void imprimir() {
    		 * 
    		 * 		System.out.println("Hola");
    		 * 
    		 * }
    		 * */
    		
    		/*Hasta el momento hemos creado colecciones list, en este caso, asignando memoria
    		 * a traves de los constructores de las clases que implementan la interfaz, para 
    		 * posteriormente utilizar el metodo add(), y tambien a partir de un array que 
    		 * daria como resultado una coleccion de tamaño fijo
    		 * 
    		 * ¿Como crear una coleccion inmutable, es decir, que no se pueda modificar, ni agregar
    		 * ni eliminarelementos, ni modificarlos?
    		 * 
    		 * */
    		
    		List<String> listaInmutable = List.of("Jeronimo", "Duglas", "Carolina");
    		
    		
    		/*Object Ordering (ordenamiento de objetos)
    		 * 
    		 * */
    		
    		List<String> nombres = Arrays.asList("Jeronimo", "Duglas", "Carolina");
    		
    		Collections.sort(nombres);
    		
    		System.out.println(nombres);
    		
    		/*
    		 * Intentar ordenar la lista de personas
    		 * 
    		 * El codigo siguiente da error, porque el tipo Persona no implementa la interfaz
    		 * comparable de Persona, a diferencia de todos los tipos de buit-in de java que si
    		 * Implementan dicha interfaz
    		 * 
    		 *  A modo de ejemplo: Vamos a establecer un criterio de ordenamiento para que se
    		 *  ordene el listado de personas, primero por el primer apellido, luego el segundo
    		 *  y si hay dos personas con el mismo primer y segundo apellido que determine el 
    		 *  nombre*/
    		
    		Collections.sort(personas);
    		
    		// Mostrar la lista de persona resultantes
    		
    		personas.stream().forEach(persona -> System.out.println(persona));
    		
    		// Como ordenar la lista de persona en orden natural inverso, es decir, lexicograficamente de la Z a la A
    		
    		
    }
}









