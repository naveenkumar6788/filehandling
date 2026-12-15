package textfiles;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class fileactions {
	
//	create a file
	public static void createFile(String filepath) throws IOException {
		File file = new File(filepath);
		if(file.createNewFile()) {
			System.out.println("File created successfully: " + file.getName());
		} else {
			System.out.println("File already exists: " + filepath);
		}
	}
	
	
//	check file is exists or not
	public static boolean fileexists(String filepath) {
		File file = new File(filepath);
		return file.exists();
	}
	
//	rename a file
	public static void renameFile(String oldfilepath, String newfilepath) {
		File oldfile = new File(oldfilepath);
		File newfile = new File(newfilepath);
		if(oldfile.exists()) {
			oldfile.renameTo(newfile);
			System.out.println("File renamed successfully");
		} else {
			System.out.println("File does not exist");
		}
	}
	
// write data into the file
	public static void writeFile(String filepath) {
		FileWriter mywriter = null;
		try {
			 mywriter = new FileWriter(filepath);
			mywriter.write("Hello, this is a sample text written to the file.");
			mywriter.close();
			System.out.println("Successfully wrote to the file.");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
//read data from the file
	public static void readFile(String filepath) {
		File file = new File(filepath);
		try {
			Scanner scanner = new Scanner(file);
			while(scanner.hasNextLine()) {
				String data = scanner.nextLine();
				System.out.println(data);
			}
			scanner.close();
		}
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
//	delete a file
	public static void deleteFile(String filepath) {
		File file = new File(filepath);
		if(file.exists()) {
			file.delete();
			System.out.println("File deleted successfully");
		} else {
			System.out.println("File does not exist");
		}
	}
	
	
	
	public static void main(String[] args) throws IOException {
		createFile("C:\\Users\\navee\\Pictures\\student1.txt");
		Boolean exists=fileexists("C:\\Users\\navee\\Pictures\\student1.txt");
		System.out.println("File exists: " + exists);
		
		renameFile("C:\\Users\\navee\\Pictures\\student1.txt", "C:\\Users\\navee\\Pictures\\student2.txt");
		writeFile("C:\\Users\\navee\\Pictures\\student2.txt");
		readFile("C:\\Users\\navee\\Pictures\\student2.txt");
		deleteFile("C:\\Users\\navee\\Pictures\\student2.txt");
		
	}
}
