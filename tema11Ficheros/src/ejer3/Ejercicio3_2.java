package ejer3;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.List;

public class Ejercicio3_2 {

	public static void main(String[] args) {
		
		List<String> listaQuijote = Arrays.asList(
					new String[] {
							"BEBER"
					});
		
		try (BufferedWriter flujoEscritura =
				Files.newBufferedWriter(Path.of("./src/ejer3/introquijote.txt"),
					Charset.defaultCharset(),
					StandardOpenOption.CREATE)){
			
			for (String string : listaQuijote) {
				flujoEscritura.write(string);
			}
			
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}catch (IOException e) {
			e.printStackTrace();
		}
		
		
	}

}
