package OrangHRM;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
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
		home.admin().click();

		Admin admin = new Admin(driver);

		admin.addPluse().click();

		Actions act = new Actions(driver);
		act.click(admin.userRole()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		act.click(admin.status()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();

		String password = ReadFromExcel.single("sheet1", 1, 2);
		admin.password().sendKeys(password);

		String empName = ReadFromExcel.single("sheet1", 1, 3);
		admin.employeeName().sendKeys(empName);// element not interactable exception (cheng the webelement xpath)
		Thread.sleep(2000);

		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		String userName = GenerateDynamicData.dynamicName(ReadFromExcel.single("sheet1", 1, 4));
//		System.out.println(userName);
		admin.username().sendKeys(userName);

		admin.confirmPassword().sendKeys(password);
		admin.save().click();

		List<WebElement> adminUser = driver.findElements(By.xpath("//div[text()='" + userName + "']"));
		assertTrue(adminUser.size() > 0, "Admine not Create");
		Reporter.log("Admine Create Successfully..", true);
	}

	// Verify change the status of existing user as disable
	@Test(enabled = false)
	public void tc_002() throws IOException, InterruptedException {

		HomePage home = new HomePage(driver);
		home.admin().click();

		Actions act = new Actions(driver);
		act.scrollFromOrigin(null, 0, 0);
	}
}
