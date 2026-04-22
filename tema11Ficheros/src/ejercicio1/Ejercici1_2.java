package ejercicio1;

import java.io.*;
import java.util.Arrays;

public class Ejercici1_2 {

	public static void main(String[] args) {

		byte[] buffer = new byte[1024*32];
		Arrays.fill(buffer,(byte)1);
		
		try(BufferedOutputStream out = new BufferedOutputStream(
											new FileOutputStream(
												new File("./str/ejercicio1/buffered2.dat")))) {
			out.write(buffer);

			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}catch (IOException e) {
			e.printStackTrace();
		}catch (Exception e) {
			// TODO: handle exception
		}
		
	}

}
