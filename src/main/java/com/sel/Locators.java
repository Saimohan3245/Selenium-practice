package com.sel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("saimoahan");
		driver.findElement(By.name("inputPassword")).sendKeys("samb");
		driver.findElement(By.className("signInBtn")).click();
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("input[Placeholder='Name']")).sendKeys("SaiMohan");
		driver.findElement(By.xpath("//input[@Placeholder='Email']")).sendKeys("saiganganapalli111@gmail.com");
		
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("9701143109");  
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		System.out.println(driver.findElement(By.cssSelector("form p")).getText());
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-container']/button[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul");
		driver.findElement(By.cssSelector("input[type*=pass]")).sendKeys("rahulshetty");
		driver.findElement(By.id("checkboxOne")).click();
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();  
		 driver.close();
		}
}