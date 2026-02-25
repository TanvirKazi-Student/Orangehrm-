package OrangHRM;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.Base.OrgBaseLogin;
import com.crm.FileUtility.ReadFromExcel;
import com.crm.FileUtility.ReadFromProperties;
import com.crm.pom.HomePage;
import com.crm.pom.Login;
import com.crm.pom.ResetPassword;

import net.bytebuddy.jar.asm.Handle;

@Listeners(com.crm.listener.WithScreenShot.class)
public class LoginModule extends OrgBaseLogin {

	// Verify that after Entering url user should be navigate to login page
	@Test(priority = 0, groups = { "smoke", "system" }, enabled = false)
	public void tc_001() throws IOException {
		String expectedUrl = ReadFromExcel.single("sheet3", 1, 1);
		String actualUrl = driver.getCurrentUrl();
		assertEquals(expectedUrl, actualUrl, "Login page not displayed");
		Reporter.log("Login page should be displayed", true);
	}

	// Verify that without Entering user name and password not navigate to login
	// page to Home Page
	@Test(priority = 1, groups = { "functional" }, enabled = false)
	public void tc_002() throws IOException {
		String expectedUrl = ReadFromExcel.single("sheet3", 1, 1);
		;
		Login log = new Login(driver);
		log.getLoginButton().click();
		String actualUrl = driver.getCurrentUrl();
		assertEquals(expectedUrl, actualUrl, "User navigated to Home Page without credentials");
		Reporter.log("User is not navigated to Home Page without credentials", true);
	}

	// Verify that after Entering user name and password navigate to login page to
	// Home Page
	@Test(priority = 2, groups = { "smoke", "functional" }, enabled = false)
	public void tc_003() throws IOException {
		String username = ReadFromProperties.Read("username");
		String password = ReadFromProperties.Read("password");
		Login log = new Login(driver);
		log.getUsername().sendKeys(username);
		log.getPassword().sendKeys(password);
		log.getLoginButton().click();
		HomePage home = new HomePage(driver);
		WebElement profileIcon = home.getProfileIcon();
		assertTrue(profileIcon.isDisplayed(), "Home page not displayed");
		Reporter.log("Home page should be displayed", true);
	}

	// Verify user sends valid data successfully
	@DataProvider(name = "login")
	public Object[][] sender() throws EncryptedDocumentException, IOException {
		String[][] str = ReadFromExcel.multiple("Sheet2");
		return str;
	}

	@Test(dataProvider = "login", enabled = false)
	public void tc_004(String username, String password) throws InterruptedException {
		if (username == null || password == null) {
			throw new RuntimeException("Test data is NULL from Excel");
		}
		Login log = new Login(driver);
		log.getUsername().sendKeys(username);
		log.getPassword().sendKeys(password);
	}

	// Login Heading should be visible on Orangehrm Login Page /Welcome Page
	@Test(priority = 5, groups = "smoke", enabled = false)
	public void tc_006() throws IOException {
		Login log = new Login(driver);
		WebElement loginIcon = log.getLoginHeading();
		assertTrue(loginIcon.isDisplayed(), "login icon is not displayed");
		Reporter.log("login icon should be displayed", true);
	}

	// Forgot Password link should be visible on Orangehrm Login Page / Welcome Page
	@Test(priority = 6, groups = "smoke", enabled = false)
	public void tc_007() throws IOException {
		Login log = new Login(driver);
		WebElement forgotPass = log.getForgotPassword();
		assertTrue(forgotPass.isDisplayed(), "Forgot Password link is not displayed");
		Reporter.log("Forgot Password link should be displayed", true);
	}

	// Verify that the Username entered in the username textbox should match the
	// expected username data.
	@Test(priority = 7, groups = "smoke", enabled = false)
	public void tc_008() throws IOException {
		String expectedResult = ReadFromProperties.Read("username");
		Login log = new Login(driver);
		String actualResult = ReadFromExcel.single("Sheet4", 1, 0);
		log.getUsername().sendKeys(actualResult);
		String enteredValue = log.getUsername().getAttribute("value");
		assertEquals(expectedResult, enteredValue, "User name input not should be same");
		Reporter.log("User name input should be same", true);
	}

	// Verify that the password entered in the password textbox should match the
	// expected password data.
	@Test(priority = 8, groups = "smoke", enabled = false)
	public void tc_009() throws IOException {
		String expectedResult = ReadFromProperties.Read("password");
		Login log = new Login(driver);
		String actualResult = ReadFromExcel.single("Sheet4", 1, 1);
		log.getPassword().sendKeys(actualResult);
		String enteredValue = log.getPassword().getAttribute("value");
		assertEquals(expectedResult, enteredValue, "Password input not should be same");
		Reporter.log("Password input should be same", true);
	}

	// Verify that the username,password entered in the username,password textbox
	// should match the expected username,password data.
	@Test(priority = 9, groups = "smoke", enabled = false)
	public void tc_010() throws IOException {
		String expectedUsername = ReadFromProperties.Read("username");
		String expectedPassword = ReadFromProperties.Read("password");
		Login log = new Login(driver);
		String actualUsername = ReadFromExcel.single("Sheet4", 1, 0);
		String actualPassword = ReadFromExcel.single("Sheet4", 1, 1);
		log.getUsername().sendKeys(actualUsername);
		log.getPassword().sendKeys(actualPassword);
		String enteredUsername = log.getUsername().getAttribute("value");
		String enteredPassword = log.getPassword().getAttribute("value");
		assertEquals(expectedUsername, enteredUsername, "Username input mismatch");
		assertEquals(expectedPassword, enteredPassword, "Password input mismatch");
		Reporter.log("Username and Password inputs verified successfully", true);
	}

	// Verify Forgot password link is displayed
	@Test(priority = 10, enabled = false)
	public void TC_11() {
		Login login = new Login(driver);
		assertTrue(login.getForgotPassword().isDisplayed(), "Forgot password link is not displayed");
		Reporter.log("Forgot password link is displayed", true);

	}

	// Verify Reset button is displayed
	@Test(priority = 11, enabled = false)
	public void tc_12() {
		Login login = new Login(driver);
		login.getForgotPassword().click();
		ResetPassword rp = new ResetPassword(driver);
		assertTrue(rp.getResetBtn().isDisplayed(), "Reset button is not displayed");
		Reporter.log("Reset button is displayed", true);
	}

//Verify Password reset is successful
	@Test(priority = 12, enabled = false)
	public void tc_13() throws Exception {
		Login login = new Login(driver);
		login.getForgotPassword().click();

		ResetPassword rp = new ResetPassword(driver);
		rp.getForgotUsername().sendKeys(ReadFromProperties.Read("username"));
		rp.getResetBtn().click();

		assertTrue(rp.getResetSuccessMsg().isDisplayed(), "Password reset is not successful");
		Reporter.log("Password reset is successful", true);
	}

// Verify Login button is enabled
	@Test(priority = 13, enabled = false)
	public void TC_14() {
		Login login = new Login(driver);
		assertTrue(login.getLoginButton().isEnabled(), "Login button is not enabled");
		Reporter.log("Login button is enabled", true);

	}

// Verify You are successfully entered Reset password page
	@Test(priority = 14, enabled = false)
	public void TC_15() {
		Login login = new Login(driver);
		login.getForgotPassword().click();
		assertTrue(driver.getCurrentUrl().contains("requestPasswordResetCode"),
				"You are not entered Reset password page");
		Reporter.log("You are successfully entered Reset password page", true);
	}

	// Verify Youtube social media icon is displayed
	@Test(priority = 16, groups = "functional", enabled = false)
	public void tc_17() throws IOException {
		Login log = new Login(driver);
		WebElement youtube = log.getYoutube();
		assertTrue(youtube.isDisplayed(), "Youtube icon is not displayed");
		Reporter.log("Youtube social media icon displayed successfully", true);
	}

	// Verify linkedIn social media icon is displayed
	@Test(priority = 18, groups = "functional", enabled = false)
	public void tc_019() throws IOException {
		Login log = new Login(driver);
		WebElement linkedIn = log.getLinkedIn();
		assertTrue(linkedIn.isDisplayed(), "linkedIn social media icon not displayed");
		Reporter.log("linkedIn social media icon is displayed Successfully", true);
	}

	// Verify linkedIn social media icon is displayed
	@Test(priority = 19, groups = "functional", enabled = false)
	public void tc_20() throws IOException {
		Login log = new Login(driver);
		WebElement facebook = log.getFacebook();
		assertTrue(facebook.isDisplayed(), "Facebook social media icon not displayed");
		Reporter.log("Facebook social media icon is displayed", true);
	}

	// Verify linkedIn social media icon is displayed
	@Test(priority = 20, groups = "functional", enabled = false)
	public void tc_21() throws IOException {
		Login log = new Login(driver);
		WebElement twitter = log.getTwitter();
		assertTrue(twitter.isDisplayed(), "Twitter social media icon not displayed");
		Reporter.log("Twitter social media icon is displayed", true);
	}

	// User is able to click on YouTube social media icon
	@Test(priority = 21, groups = "functinal", enabled = false)
	public void tc_22() throws IOException {
		Login log = new Login(driver);
		WebElement youtub = log.getYoutube();
		Actions act = new Actions(driver);
		act.scrollToElement(youtub).perform();
		youtub.click();
		assertTrue(youtub.isEnabled(), "Youtube social media icon not clicked");
		Reporter.log("Youtube social media icon is clicked", true);
	}

	// User is able to click on Twitter social media icon
	@Test(priority = 22, groups = "functional", enabled = false)
	public void tc_23() throws IOException {

		Login log = new Login(driver);
		WebElement twitter = log.getTwitter();
		Actions act = new Actions(driver);
		act.scrollToElement(twitter).perform();
		twitter.click();
		assertTrue(twitter.isEnabled(), "Twitter social media icon not clicked");
		Reporter.log("Twitter social media icon is clicked", true);

	}

	// User is able to click on linkedIn social media icon
	@Test(priority = 23, groups = "functional", enabled = false)
	public void tc_24() throws IOException {
		Login log = new Login(driver);
		WebElement linkedIn = log.getLinkedIn();
		Actions act = new Actions(driver);
		act.scrollToElement(linkedIn).perform();
		linkedIn.click();
		assertTrue(linkedIn.isEnabled(), "linkedIn social media icon not clicked");
		Reporter.log("linkedIn social media icon is clicked", true);
	}

	// User is able to click on FaceBook social media icon

	@Test(priority = 24, groups = "functional", enabled = false)
	public void tc_25() throws IOException {
		Login log = new Login(driver);
		WebElement facebook = log.getFacebook();
		Actions act = new Actions(driver);
		act.scrollToElement(facebook).perform();
		facebook.click();
		assertTrue(facebook.isEnabled(), "Facebook social media icon not clicked");
		Reporter.log("Facebook social media icon is clicked", true);
	}

	// Verify user name icon should be displayed on login page
	@Test(priority = 25, groups = "functional", enabled = false)
	public void tc_26() throws IOException {
		Login log = new Login(driver);
		WebElement userNameIcon = log.getUsernameIcon();
		assertTrue(userNameIcon.isDisplayed(), "user name icon not displayed on login page");
		Reporter.log("user name icon  displayed on login page", true);
	}

	// Verify password icon should be displayed on login page
	@Test(priority = 26, groups = "functional", enabled = false)
	public void tc_27() throws IOException {
		Login log = new Login(driver);
		WebElement passwordIcon = log.getPasswordIcon();
		assertTrue(passwordIcon.isDisplayed(), "password icon not displayed on login page");
		Reporter.log("password icon  displayed on login page", true);
	}

	// verify Cancel Button is Enabled
	@Test(priority = 27, enabled = false)
	public void tc_28() {
		Login login = new Login(driver);
		login.getForgotPassword().click();
		ResetPassword rp = new ResetPassword(driver);
		WebElement cancelBtn = rp.getCancelBtn();
		assertTrue(cancelBtn.isEnabled(), "Cancel Button is not Enabled");
		Reporter.log("Cancel Button  is Enabled", true);
	}

////	Verify Whether after clicking youtube social media icon it will navigated to
////	Youtube page
//	@Test(priority = 28, groups = "Integration,System", enabled = true)
//	public void tc_29() throws IOException {
//		String expectedTital = "OrangeHRM Inc - YouTube";
//		Login log = new Login(driver);		
//		WebElement youtub = log.getYoutube();
//		Actions act = new Actions(driver);
//		act.scrollToElement(youtub).perform();
//		youtub.click();		
//		here switch the controler youtub page and take the 
//		driver.switchTo().window(String Handle);
//		String actualTital = driver.getTitle();
//		assertEquals(expectedTital, actualTital, "Youtube social media icon not navigated to youtub page");
//		Reporter.log("Youtube social media icon navigated to youtub page", true);
//	}

}
