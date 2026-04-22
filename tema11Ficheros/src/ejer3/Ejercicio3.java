package ejer3;

import java.io.File;
import java.io.FileWriter;
import java.nio.charset.Charset;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		String intro = "En un lugar de la mancha dond camión";
		
		try (FileWriter flujoEscritura = new FileWriter(
											new File("./src/ejer3/introquijote.txt"),
											Charset.defaultCharset(),
											true)){
			
			flujoEscritura.write(intro);
			flujoEscritura.write("\n");
			
			for (char c : intro.toCharArray()) {
				flujoEscritura.write(c);
			}
			
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
	}

}
