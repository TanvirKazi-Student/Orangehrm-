package OrangHRM;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.Base.OrgBases;
import com.crm.pom.HomePage;
import com.crm.pom.Login;

@Listeners(com.crm.listener.WithScreenShot.class)
public class LoginModule extends OrgBases {

	// Verify that after Entering url user should be navigate to login page
	@Test
	public void tc_001() throws IOException {
		String expectedUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		preCondition();
		String actualUrl = driver.getCurrentUrl();
		assertEquals(expectedUrl, actualUrl, "Login page not displayed");
		Reporter.log("Login page should be displayed", true);
		postCondition();
	}

	// Verify that without Entering user name and password not navigate to login
	// page to Home Page
	@Test
	public void tc_002() throws IOException {
		String expectedUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		preCondition();
		Login log = new Login(driver);
		log.loginButton().click();
		String actualUrl = driver.getCurrentUrl();
		assertEquals(expectedUrl, actualUrl, "navigate login page to home page");
		Reporter.log("not navigate login page to home page", true);
		postCondition();
	}

	// Verify that after Entering user name and password navigate to login page to
	// Home Page
	@Test
	public void tc_003() throws IOException {
		preCondition();
		login();
		HomePage home = new HomePage(driver);
		WebElement profileIcon = home.profile_icon();
		assertTrue(profileIcon.isDisplayed(), "Home page not displayed");
		Reporter.log("Home page should be displayed", true);
		postCondition();
	}

	// Login icon should be visible on Orangehrm Login Page /Welcome Page
	@Test
	public void tc_004() throws IOException {
		preCondition();
		Login log = new Login(driver);
		WebElement loginIcon = log.loginIcon();
		assertTrue(loginIcon.isDisplayed(), "login icon is not displayed");
		Reporter.log("login icon should be displayed", true);
		postCondition();
	}

	// Forgot Password link should be visible on Orangehrm Login Page / Welcome Page
	@Test
	public void tc_005() throws IOException {
		preCondition();
		Login log = new Login(driver);
		WebElement forgotPass = log.forgot_password();
		assertTrue(forgotPass.isDisplayed(), "Forgot Password link is not displayed");
		Reporter.log("Forgot Password link should be displayed", true);
		postCondition();
	}

	// User is able to click on Youtube social media icon
	@Test
	public void tc_006() throws IOException {
		preCondition();
		Login log = new Login(driver);
		WebElement youtub = log.youtube();
		youtub.click();
		assertTrue(youtub.isEnabled(), "Youtube social media icon not clicked");
		Reporter.log("Youtube social media icon is clicked", true);
		postCondition();
	}

	// User is able to click on linkedin social media icon
	@Test
	public void tc_007() throws IOException {
		preCondition();
		Login log = new Login(driver);
		WebElement linkedIn = log.linkedIn();
		linkedIn.click();
		assertTrue(linkedIn.isEnabled(), "linkedIn social media icon not clicked");
		Reporter.log("linkedIn social media icon is clicked", true);
		postCondition();
	}

	// User is able to click on Facebook social media icon

	@Test
	public void tc_008() throws IOException {
		preCondition();
		Login log = new Login(driver);
		WebElement facebook = log.facebook();
		facebook.click();
		assertTrue(facebook.isEnabled(), "Facebook social media icon not clicked");
		Reporter.log("Facebook social media icon is clicked", true);
		postCondition();
	}

	// User is able to click on Twitter social media icon
	@Test
	public void tc_009() throws IOException {
		preCondition();
		Login log = new Login(driver);
		WebElement twitter = log.twitter();
		twitter.click();
		assertTrue(twitter.isEnabled(), "Twitter social media icon not clicked");
		Reporter.log("Twitter social media icon is clicked", true);
		postCondition();
	}

//	Verify Whether after clicking youtube social media icon it will navigated to
//	Youtube page
	@Test
	public void tc_010() throws IOException {
		String expectedTital = "";
		preCondition();
		Login log = new Login(driver);
		WebElement youtub = log.youtube();
		youtub.click();
		String actualTital = driver.getTitle();
		assertEquals(expectedTital, actualTital, "Youtube social media icon not navigated to youtub page");
		Reporter.log("Youtube social media icon navigated to youtub page", true);
		postCondition();
	}

//	Verify Whethe after clicking facebook social media icon it will navigated to
//	facebook  page
	@Test
	public void tc_011() throws IOException {
		String expectedTital = "";
		preCondition();
		Login log = new Login(driver);
		WebElement facebook = log.facebook();
		facebook.click();
		String actualTital = driver.getTitle();
		assertEquals(expectedTital, actualTital, "Facebook social media icon not navigated to youtub page");
		Reporter.log("Facebook social media icon navigated to youtub page", true);
		postCondition();
	}

//	Verify Whether after clicking linkedin social media icon it will navigated to
//	linkedin page
	@Test
	public void tc_012() throws IOException {
		String expectedTital = "";
		preCondition();
		Login log = new Login(driver);
		WebElement linkedIn = log.linkedIn();
		linkedIn.click();
		String actualTital = driver.getTitle();
		assertEquals(expectedTital, actualTital, "Linkedin social media icon not navigated to youtub page");
		Reporter.log("Linkedin social media icon navigated to youtub page", true);
		postCondition();
	}

//	Verify Whether after clicking Twitter social media icon it will navigated to
//	Twitter page
	@Test
	public void tc_013() throws IOException {
		String expectedTital = "";
		preCondition();
		Login log = new Login(driver);
		WebElement twitter = log.twitter();
		twitter.click();
		String actualTital = driver.getTitle();
		assertEquals(expectedTital, actualTital, "Twitter social media icon not navigated to youtub page");
		Reporter.log("Twitter social media icon navigated to youtub page", true);
		postCondition();
	}

}
