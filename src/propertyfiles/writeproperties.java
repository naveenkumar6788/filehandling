package propertyfiles;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class writeproperties {
	public static void main(String[] args) throws IOException {
		Properties prop=new Properties();
		prop.setProperty("username", "admin");
		prop.setProperty("password", "admin123");
		prop.setProperty("url", "jdbc:mysql://localhost:3306/mydatabase");	
		prop.setProperty("driver", "com.mysql.cj.jdbc.Driver");
		prop.setProperty("maxConnections", "10");
		String filepath=System.getProperty("user.dir")+"\\Data\\config.properties";
		FileOutputStream file=new FileOutputStream(filepath);
		prop.store(file, "Database Configuration");
		file.close();
		System.out.println("Properties file created successfully at: " + filepath);
	}
}
