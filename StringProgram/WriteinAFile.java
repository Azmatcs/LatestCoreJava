package StringProgram;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WriteinAFile {

	public static void main(String[] args) throws IOException {
	FileWriter file=new FileWriter("C:\\Users\\user\\git\\CoreJava\\CoreJava\\folder\\write.txt");
	BufferedWriter bf=new BufferedWriter(file);
	bf.write("Hello");
	bf.write("Believe in Allah Almighty");
	System.out.println("Finished!!");
	bf.close();
	
	}

}
