package com.sel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumIntro {

	public static void main(String[] args) {
		//System.setProperty("webdriver.chrome.driver","C:\\Users\\DELL\\Downloads\\chrome-headless-shell-win64\\chrome-headless-shell-win64");
		WebDriver driver=new ChromeDriver();
	driver.get("https://rahulshettyacademy.com");
System.out.println(driver.getTitle());
System.out.println(driver.getCurrentUrl());
driver.quit();
	}

}
