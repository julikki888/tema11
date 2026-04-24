package ejer7;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.util.Scanner;

public class Ejer7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// Pedir al usuario el nombre del archivo que queremos encriptar
		System.out.print("Nombre del archivo a encriptar: ");
		String nombreFile = sc.nextLine();
		 // Por ejemplo: "./src/ejercicio7/FicheroEncriptado.java", "c:/datos.txt", ...
		// Crear el fichero encriptado
		crearFicheroEncriptado(nombreFile);
		System.out.println("El fichero encriptado ha sido creado");
		System.out.println("Pulse una tecla para visualizar el archivo creado...");
		sc.nextLine();
		mostrarFicheroEncriptado(nombreFile);
		sc.close();
		}

	private static void crearFicheroEncriptado(String nombreFile) {
		
		try (BufferedWriter bw = new BufferedWriter(
									new FileWriter(
										new File(nombreFile)))) {
			
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}

	private static void mostrarFicheroEncriptado(String nombreFile) {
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
