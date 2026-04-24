package com.example;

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
    }
}
