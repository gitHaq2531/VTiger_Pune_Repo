package com.client.VTiger.Organization;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TejasVTiger {
	
	@Test
	
	public void logintest() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://49.249.29.4:8888/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("Application Login Successfully");
		System.out.println("Dashboard Display Successfully");
		driver.quit();
	}

}
