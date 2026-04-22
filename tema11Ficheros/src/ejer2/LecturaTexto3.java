package ejer2;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class LecturaTexto3 {

	public static void main(String[] args) {
		
		byte[] buffer = new byte[1024*32];
		
		try (InputStream flujoLectura = Files.newInputStream(Path.of("./src/ejercicio1/buffered.dat"))) {
			
			buffer = flujoLectura.readAllBytes();
			System.out.println(Arrays.toString(buffer));
			
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
