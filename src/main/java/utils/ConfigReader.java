package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private static final Properties props = new Properties();

	static
	{
		try {
				props.load(new FileInputStream("src/main/resources/config.properties"));
		} catch (IOException e) {
			throw new RuntimeException("Failed to load config.properties", e);
		}
	
	}


	public static String get(String key) {
		return props.getProperty(key);
	}


	public static int getInt(String key, int def) {
		try 
		{
			return Integer.parseInt(props.getProperty(key));
		} catch (Exception e) {
			return def;
		}
	}
}
