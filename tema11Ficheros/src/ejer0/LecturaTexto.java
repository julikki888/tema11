package ejer0;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class LecturaTexto {

	public static void main(String[] args) {
		
		try (BufferedReader flujoLectura = new BufferedReader(
												new FileReader(
													new File("./src/ejer0/Prueba.txt")))) {
			
			int caracter = flujoLectura.read();
			while (caracter!=-1) {
				System.out.print((char)caracter);
				caracter = flujoLectura.read();
			} ;
			
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
