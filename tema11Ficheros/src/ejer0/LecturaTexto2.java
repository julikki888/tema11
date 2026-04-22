package ejer0;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class LecturaTexto2 {

	public static void main(String[] args) {
		
		try (BufferedReader flujoLectura = new BufferedReader(
												new FileReader(
													new File("./src/ejer0/Prueba.txt")))) {
			
			String cadena = flujoLectura.readLine();
			while (cadena!=null) {
				System.out.println(cadena);
				cadena = flujoLectura.readLine();
			} ;
			
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
