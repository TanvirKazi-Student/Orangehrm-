package com.crm.Base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.FileUtility.Read;
import com.crm.FileUtility.ReadFromProperties;
import com.crm.pom.HomePage;
import com.crm.pom.Login;

public class OrgBase {

	public static WebDriver driver = null;
	public static WebDriverWait wait;

	@BeforeClass
	public void preCondition() throws IOException {

		ChromeOptions ops = new ChromeOptions();
		ops.addArguments("--disable-notifications");

		String browser = ReadFromProperties.Read("browser");

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver(ops);
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("safari")) {
			driver = new SafariDriver();
		} else {
			driver = new ChromeDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		String url = ReadFromProperties.Read("url");
		driver.get(url);
	}

	@BeforeMethod
	public void login() throws IOException {
		String username = ReadFromProperties.Read("username");
		String password = ReadFromProperties.Read("password");
		Login log = new Login(driver);
		log.getUsername().sendKeys(username);
		log.getPassword().sendKeys(password);
		log.getLoginButton().click();
	}

	@AfterMethod
	public void logout() throws InterruptedException {
		HomePage home = new HomePage(driver);
		home.getProfileIcon().click();
		home.getLogout().click();
	}

	@AfterClass
	public void postCondition() {
		driver.quit();
	}
}
