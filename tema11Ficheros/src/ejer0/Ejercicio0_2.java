package ejer0;

import java.io.*;

public class Ejercicio0_2 {

	public static void main(String[] args) {

		BufferedWriter flujoEscritura = null;
		
		System.out.println("Inicio Programa");
		
		try {
			flujoEscritura = new BufferedWriter(
												new FileWriter(
													new File("./src/ejer0/Prueba.txt"),true));
			
			System.out.println("Escribindo datos en el archivo");
			
			flujoEscritura.write("Primera linea de escritura en el archivo");
			flujoEscritura.write(9);
			flujoEscritura.write(67);
			flujoEscritura.write("\r\n");//salto de linea NO ACONSEJABLE
			flujoEscritura.write(322);
			flujoEscritura.newLine();//Salto de linea preferible y recomendado
			flujoEscritura.write("FIN");
			flujoEscritura.newLine();
			
		}catch (FileNotFoundException e) {
			e.printStackTrace();
		}catch (IOException e) {
			e.printStackTrace();
		}
		finally {
			try {
				if(flujoEscritura != null) flujoEscritura.close();
			} catch (IOException e) {
			}
			
		}
		
	}

}
