package com.client.VTiger.Organization;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class SnehaTest {
	
	@Test
	public void test() {
		System.out.println("Passed");
	}
	

	@Test
	public void propertiesUtility() throws IOException {
		
		FileInputStream fis = new FileInputStream("path");
		Properties p = new Properties();
		p.load(fis);
		p.getProperty("key");
	}
}
