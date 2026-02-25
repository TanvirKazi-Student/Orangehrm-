package OrangHRM;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.crm.Base.OrgBase;
import com.crm.FileUtility.ReadFromExcel;
import com.crm.JavaUtility.GenerateDynamicData;
import com.crm.pom.Admin;
import com.crm.pom.HomePage;

@Listeners(com.crm.listener.WithScreenShot.class)
public class AdminModule extends OrgBase {

	// Verify Admin should be added
	@Test(enabled = true)
	public void tc_001() throws IOException, InterruptedException {
		HomePage home = new HomePage(driver);
		home.getAdminMenu().click();

		Admin admin = new Admin(driver);

		admin.getAddPluse().click();

		Actions act = new Actions(driver);
		act.click(admin.getAddUserRoleDropdown()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		act.click(admin.getStatusDropdown()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		String password = ReadFromExcel.single("sheet1", 1, 2);
		admin.getPasswordTB().sendKeys(password);

		String empName = ReadFromExcel.single("sheet1", 1, 3);
		admin.getAddEmployeeNameTB().sendKeys(empName);// element not interactable exception (cheng the webelement
														// xpath)
		Thread.sleep(2000);

		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		String userName = GenerateDynamicData.dynamicName(ReadFromExcel.single("sheet1", 1, 4));
		// System.out.println(userName);
		admin.getAddUsernameTB().sendKeys(userName);

		admin.getConfirmPasswordTB().sendKeys(password);
		admin.getSaveButton().click();

		List<WebElement> adminUser = driver.findElements(By.xpath("//div[text()='" + userName + "']"));
		assertTrue(adminUser.size() > 0, "Admine not Create");
		Reporter.log("Admine Create Successfully..", true);

	}

	// Verify Admin added should be deleted successfully

	@Test(enabled = true)
	public void tc_002() throws IOException, InterruptedException {
		HomePage home = new HomePage(driver);
		home.getAdminMenu().click();

		Admin admin = new Admin(driver);

		admin.getAddPluse().click();

		Actions act = new Actions(driver);
		act.click(admin.getAddUserRoleDropdown()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		act.click(admin.getStatusDropdown()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		String password = ReadFromExcel.single("sheet1", 1, 2);
		admin.getPasswordTB().sendKeys(password);

		String empName = ReadFromExcel.single("sheet1", 1, 3);
		admin.getAddEmployeeNameTB().sendKeys(empName);// element not interactable exception (cheng the webelement
														// xpath)
		Thread.sleep(2000);

		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		String userName = GenerateDynamicData.dynamicName(ReadFromExcel.single("sheet1", 1, 4));
		// System.out.println(userName);
		admin.getAddUsernameTB().sendKeys(userName);

		admin.getConfirmPasswordTB().sendKeys(password);
		admin.getSaveButton().click();

		List<WebElement> adminUser = driver.findElements(By.xpath("//div[text()='" + userName + "']"));
		assertTrue(adminUser.size() > 0, "Admine not Create");
		Reporter.log("Admine Create Successfully..", true);

		WebElement checkbox = driver.findElement(By.xpath("//div[text()='" + userName
				+ "']/ancestor::div[@role='row']//i[contains(@class,'oxd-checkbox-input-icon')]"));

		checkbox.click();

		WebElement getDeleteIcon = driver.findElement(By.xpath("//div[text()='" + userName
				+ "']/ancestor::div[@role='row']" + "//button[.//i[contains(@class,'bi-trash')]]"));

		getDeleteIcon.click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement confirmDelete = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Yes, Delete']")));

		confirmDelete.click();

		Reporter.log("Admin deleted successfully", true);
	}

//	// Verify change the status of existing user as disable
//	@Test(enabled = false)
//	public void tc_002() throws IOException, InterruptedException {
//
//		HomePage home = new HomePage(driver);
//		home.getAdminMenu().click();
//
//		Actions act = new Actions(driver);
//		act.scrollFromOrigin(null, 0, 0);
//	}
}
