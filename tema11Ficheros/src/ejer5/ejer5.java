package ejer5;

import java.io.*;
import java.util.Scanner;

public class ejer5 {

	public static void main(String[] args) {
		System.out.println("Cifrado cesar creado perfectamente crak");

		int tamannoBuffer = 1024*16;
		byte [] buffer = new byte[tamannoBuffer];
		
		File archivoFile = solicitarNombre();
		
		try (BufferedInputStream bin = new BufferedInputStream(new FileInputStream(archivoFile));
			 BufferedOutputStream bout = new BufferedOutputStream(new FileOutputStream("./src/ejer5/copia"))){
			
			int cantidadBytes;
			while((cantidadBytes = bin.read(buffer,0,tamannoBuffer))!=-1) {
				bout.write(buffer,0,cantidadBytes);
			}
			
			
		} catch (Exception e) {
			
		}
		
	}

	private static File solicitarNombre() {
		
		String nomArchivo = "";
		
		try (Scanner sc = new Scanner(System.in)){
			System.out.println("Nombre del archivo a copiar");
			nomArchivo = sc.next();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		File archiFile = new File(nomArchivo);
		
		return archiFile;
	}

}
