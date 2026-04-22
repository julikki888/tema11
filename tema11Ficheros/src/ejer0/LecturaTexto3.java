package ejer0;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class LecturaTexto3 {

	public static void main(String[] args) {
		
		try (BufferedReader flujoLectura = new BufferedReader(
												new FileReader(
													new File("./src/ejer0/Prueba.txt")))) {
			
			String cadena = flujoLectura.readAllAsString();//Metodo de la version 25
			
			System.out.println(cadena);
			
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
