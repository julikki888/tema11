package ejer6;

import java.io.*;
import java.nio.file.Path;
import java.util.Scanner;

public class ejer6 {

	public static void main(String[] args) {
		
		try(Scanner sc = new Scanner(
				Path.of("/srt/ejer6/ejer6"))){
			String linea;
			while(sc.hasNextLine()) { //mientras queden lineas en el fichero
				linea = sc.nextLine(); // Leer una linea del fichero
				
				System.out.println(linea); //Mostrar la linea en consolo
			}
			
		}catch (FileNotFoundException e) {
			
		}catch (IOException e) {
			
		}
		


	}

}
