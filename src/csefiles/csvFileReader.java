package csefiles;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class csvFileReader {
	public static void main(String[] args) throws FileNotFoundException {
//		File file=new File(System.getProperty("user.dir")+"\\Data\\students.csv");
//		Scanner scanner=new Scanner(file);
//		scanner.useDelimiter(",");
//		while(scanner.hasNext()) {
//			System.out.println(scanner.next()+"\t");
//		}
//		scanner.close();
		
		String csvFilepath=System.getProperty("user.dir")+"\\Data\\students.csv";
		FileReader fileReader=new FileReader(csvFilepath);
		BufferedReader bufferedReader=new BufferedReader(fileReader);
		while(true) {
			try {
				String line=bufferedReader.readLine();
				if(line==null) {
					break;
				}
				String[] data=line.split(",");
				for(String value:data) {
					System.out.print(value+"\t");
				}
				System.out.println();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}
