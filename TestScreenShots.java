package com.ScreenshotsDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.Library.Reusability;

public class TestScreenShots {
	
	@Test
	public void Browser() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://auth.hollandandbarrett.com/u/login?");
		
		Reusability.captureScreenshot(driver,"Google Application - Screenshot");
		driver.findElement(By.id("username")).sendKeys("sahilsinghrnc@gmail.com");
		driver.findElement(By.id("password")).sendKeys("sahil@123");
		
		driver.findElement(By.xpath("/html/body/main/section/div/div/div/form/div[3]/button")).click();
		
		Reusability.captureScreenshot(driver, "H&B Login page");
		driver.quit();
		
		
		
		
	}

}
