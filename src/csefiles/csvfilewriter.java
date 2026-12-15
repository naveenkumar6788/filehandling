package csefiles;

import java.io.FileWriter;
import java.io.IOException;

public class csvfilewriter {
	public static void main(String[] args) throws IOException {
		String csvFilepath=System.getProperty("user.dir")+"\\Data\\students.csv";
		FileWriter writer=new FileWriter(csvFilepath);
		
		writer.append("Name,Age,Grade\n");
		writer.append("John Doe,20,A\n");
		writer.append("Jane Smith,19,B\n");	
		writer.append("Alice Johnson,21,A\n");
		writer.append("Bob Brown,22,C\n");
		writer.close();
		System.out.println("CSV file created successfully at: " + csvFilepath);
	}
}
