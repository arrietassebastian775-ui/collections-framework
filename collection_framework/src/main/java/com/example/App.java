package com.example;

import java.time.LocalDate;
import java.time.Month;
import java.util.Arrays;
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
    	
    	List<Persona> personas = null;
    	
    	Persona persona1 = Persona.builder()
    			.nombre("Douglas")
    			.primerApellido("Tayron")
    			.segundoApellido("Gonzales")
    			.fechaDeNacimiento(LocalDate.of(1995, Month.JANUARY, 20))
    			.genero(Genero.HOMBRE)
    			.build();
    	
    	personas.add(persona1);
    }
}









