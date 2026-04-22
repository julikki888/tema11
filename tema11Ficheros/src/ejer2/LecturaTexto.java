package ejer2;

import java.io.*;

public class LecturaTexto {

	public static void main(String[] args) {
		
		try (BufferedInputStream flujoLectura = new BufferedInputStream(
													new FileInputStream(
														new File("./src/ejercicio1/buffered.dat")))) {
			
			int caracter;
			while ((caracter = flujoLectura.read()) !=-1) {
				System.out.print(caracter);
				caracter = flujoLectura.read();
			} ;
			
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
