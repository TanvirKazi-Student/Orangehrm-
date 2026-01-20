package com.crm.Base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.FileUtility.Read;
import com.crm.pom.HomePage;
import com.crm.pom.Login;

public class OrgBase {
	public static WebDriver driver = null;

	@BeforeClass
	public void preCondition() throws IOException {
		String browser = Read.main("browser");
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}

		else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}

		else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}

		else if (browser.equalsIgnoreCase("safari")) {
			driver = new SafariDriver();
		} else {
			driver = new ChromeDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		String url = Read.main("url");
		driver.get(url);
	}

	@BeforeMethod
	public void login() throws IOException {
		String username = Read.main("username");
		String password = Read.main("password");
		Login log = new Login(driver);
		log.username().sendKeys(username);
		log.password().sendKeys(password);
		log.loginButton().click();
	}
//
//	@AfterMethod
//	public void logout() throws InterruptedException {
//		HomePage home = new HomePage(driver);
//		home.profile_icon().click();
//		home.logout().click();
//	}
//
//	@AfterClass
//	public void postCondition() {
//		driver.quit();
//	}

}
