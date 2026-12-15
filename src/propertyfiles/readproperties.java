package propertyfiles;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class readproperties {
	
	
	public static void main(String[] args) throws IOException {
		Properties prop=new Properties();
		String filepath=System.getProperty("user.dir")+"\\Data\\config.properties";
		FileInputStream file=new FileInputStream(filepath);
		prop.load(file);
		String username=prop.getProperty("username");
		String password=prop.getProperty("password");
		String url=prop.getProperty("url");
		System.out.println("Username: " + username);
		System.out.println("Password: " + password);
		System.out.println("URL: " + url);
		
		Set<String> propertyNames = prop.stringPropertyNames();
		System.out.println("All properties in the file:" + propertyNames);
		
		Set<Object> keys = prop.keySet();
		System.out.println("All keys in the file:" + keys);
		
		Collection<Object> values = prop.values();
		System.out.println("All values in the file:" + values);
		
		for(String key:prop.stringPropertyNames()) {
			String value=prop.getProperty(key);
			System.out.println(key + " = " + value);
			
		}
	}
}
