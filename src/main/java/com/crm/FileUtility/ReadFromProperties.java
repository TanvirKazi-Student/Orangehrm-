package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadFromProperties {

	public static String Read(String key) throws IOException {
		Properties prop = new Properties();
		FileInputStream file = new FileInputStream(".\\src\\test\\resources\\configuration.properties");
		prop.load(file);
		String data = prop.getProperty(key);
		return data;
	}
}
