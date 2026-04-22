package ejer2;

import java.io.*;
import java.util.Arrays;

public class LecturaTexto2 {

	public static void main(String[] args) {
		
		byte[] buffer = new byte[1024*32];
		
		try (BufferedInputStream flujoLectura = new BufferedInputStream(
													new FileInputStream(
														new File("./src/ejercicio1/buffered.dat")))) {
			
			
			buffer = flujoLectura.readAllBytes();
			System.out.println(Arrays.toString(buffer));
			
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
