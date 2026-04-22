package ejer0;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class LecturaTexto4 {

	public static void main(String[] args) {
		
		try (BufferedReader flujoLectura = new BufferedReader(
												new FileReader(
													new File("./src/ejer0/Prueba.txt")))) {
			
			List<String> lineas = flujoLectura.readAllLines();
			
			for (String lin : lineas) {
				System.out.println(lin);
			}
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
