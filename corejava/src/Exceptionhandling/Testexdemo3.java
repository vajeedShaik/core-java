package Exceptionhandling;
import java.io.File;
import java.io.IOException;
import java.io.FileReader;

public class Testexdemo3 {

	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub
		File f  = new File("C:\\Users\\alhee\\OneDrive\\vajeed block\\python file\\vajeedtest.txt");
//		boolean status = f.createNewFile();
//		
//		if(status) {
//			System.out.println("successfull");
//		}else {
//			System.out.println("unsuccessfull");
//		}
		
		FileReader fr = new FileReader(f);
		int i = fr.read();
		while (i!=-1) {
		 System.out.print((char)i);
		 i = fr.read();
		}
	
	
			

	}

}
