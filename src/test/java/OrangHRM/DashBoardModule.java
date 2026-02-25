package OrangHRM;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.crm.Base.OrgBase;
import com.crm.FileUtility.ReadFromExcel;
import com.crm.pom.ApplyLeave;
import com.crm.pom.AssignLeave;
import com.crm.pom.DashBoard;
import com.crm.pom.LeaveList;
import com.crm.pom.Timesheet;

@Listeners(com.crm.listener.WithScreenShot.class)
public class DashBoardModule extends OrgBase {

	public DashBoard dashboard;
	public AssignLeave assignLeave;
	public ApplyLeave applyLeave;
	public LeaveList leaveList;
	public Timesheet timesheet;
	public WebDriverWait wait;

//	@Test(priority = -1, enabled = true)
//	public void assignLeaveFlow() throws InterruptedException, EncryptedDocumentException, IOException {
//		dashboard = new DashBoard(driver);
//		assignLeave = new AssignLeave(driver);
//
//		dashboard.assignLeave().click();
//		String empName = ReadFromExcel.single("Sheet5", 1, 0);
//		assignLeave.empName().sendKeys(empName);
//		Thread.sleep(3000);
//		Actions act = new Actions(driver);
//		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
//
//		assignLeave.leaveType().click();
//		new Actions(driver).sendKeys(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
//
//		String fromdate = ReadFromExcel.single("Sheet5", 1, 1);
//		assignLeave.fromDate().sendKeys(fromdate);
//		assignLeave.toDate().click();
//		assignLeave.assignBtn().click();
//
//		Assert.assertTrue(driver.getCurrentUrl().contains("assignLeave"));
//	}


	@Test(priority = 0, enabled = false)
	public void verifyDashBoardAfterLogin() {
		dashboard = new DashBoard(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement widgetGrid = wait.until(ExpectedConditions.visibilityOf(dashboard.getWidgetgrid()));
		Assert.assertTrue(widgetGrid.isDisplayed(), "Dashboard is not visible after login");
	}	

	@Test(priority = 1, enabled = false)
	public void verifyNavbarVisibility() {
		dashboard = new DashBoard(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement navbar = wait.until(ExpectedConditions.visibilityOf(dashboard.getNavbarItems()));
		Assert.assertTrue(navbar.isDisplayed(), "Navbar items not visible!");
	}

	@Test(priority = 2, enabled = false)
	public void assignLeaveEmployeeOnly() throws EncryptedDocumentException, IOException, InterruptedException {
		dashboard = new DashBoard(driver);
		assignLeave = new AssignLeave(driver);
		dashboard.assignLeave().click();
		String empName = ReadFromExcel.single("Sheet5", 1, 0);
		assignLeave.empName().sendKeys(empName);
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		Assert.assertTrue(assignLeave.empName().isDisplayed());
	}

	@Test(priority = 3, enabled = false)
	public void assignLeaveTypeSelection() {
		dashboard = new DashBoard(driver);
		assignLeave = new AssignLeave(driver);
		dashboard.assignLeave().click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.elementToBeClickable(assignLeave.leaveType())).click();

		wait.until(ExpectedConditions.visibilityOf(assignLeave.leaveTypeOption())).click();

		new Actions(driver).sendKeys(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		Assert.assertTrue(assignLeave.leaveType().isDisplayed());
	}
//
//	@Test(priority = 4, enabled = false)
//	public void applyLeaveFlow() throws EncryptedDocumentException, IOException, InterruptedException {
//
//		dashboard = new DashBoard(driver);
//		applyLeave = new ApplyLeave(driver);
//
//		// Click Apply Leave from dashboard
//		dashboard.applyLeave().click();
//
//		applyLeave.myLeave().click();
//		Thread.sleep(2000);
//
//		applyLeave.apply().click();
//
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//		wait.until(ExpectedConditions.invisibilityOfAllElements(applyLeave.loader()));
//
//		wait.until(ExpectedConditions.elementToBeClickable(applyLeave.leaveType())).click();
//
//		new Actions(driver).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
//
//		String fromDate = ReadFromExcel.single("Sheet5", 1, 1);
//		applyLeave.fromDate().sendKeys(fromDate);
//
//		applyLeave.toDate().click();
//
//		String comments = ReadFromExcel.single("Sheet5", 1, 2);
//		applyLeave.comments().sendKeys(comments);
//
//		wait.until(ExpectedConditions.elementToBeClickable(applyLeave.applyButton())).click();
//
//		Assert.assertTrue(driver.getCurrentUrl().contains("applyLeave"));
//	}
//
//	@Test(priority = 5, enabled = false)
//	public void applyLeaveComments() throws EncryptedDocumentException, IOException {
//
//		dashboard = new DashBoard(driver);
//		applyLeave = new ApplyLeave(driver);
//		dashboard.applyLeave().click();
//		String comments = ReadFromExcel.single("Sheet5", 1, 2);
//		applyLeave.comments().sendKeys(comments);
//		Assert.assertTrue(applyLeave.comments().isDisplayed());
//	}
//
//	@Test(priority = 6, enabled = false)
//	public void leaveListNavigation() {
//		dashboard = new DashBoard(driver);
//		leaveList = new LeaveList(driver);
//		dashboard.leaveList().click();
//		leaveList = new LeaveList(driver);
//		Assert.assertTrue(driver.getCurrentUrl().contains("leave"));
//	}
//
//	@Test(priority = 7, enabled = false)
//	public void leaveListSearch() throws EncryptedDocumentException, IOException {
//		dashboard = new DashBoard(driver);
//		leaveList = new LeaveList(driver);
//		dashboard.leaveList().click();
//		String fromdate = ReadFromExcel.single("Sheet5", 1, 1);
//		leaveList.fromDate().sendKeys(fromdate);
//		leaveList.toDate().click();
//		;
//		leaveList.searchButton().click();
//		Assert.assertTrue(leaveList.searchButton().isEnabled());
//	}
//
//	@Test(priority = 8, enabled = false)
//	public void leaveListReset() {
//		dashboard = new DashBoard(driver);
//		leaveList = new LeaveList(driver);
//		dashboard.leaveList().click();
//		leaveList.resetButton().click();
//		Assert.assertTrue(leaveList.resetButton().isDisplayed());
//	}
//
//	@Test(priority = 9, enabled = false)
//	public void timesheetNavigation() {
//
//		dashboard = new DashBoard(driver);
//		timesheet = new Timesheet(driver);
//		dashboard.timesheets().click();
//		timesheet = new Timesheet(driver);
//		Assert.assertTrue(driver.getCurrentUrl().contains("time"));
//	}
//
//	@Test(priority = 10, enabled = false)
//	public void viewTimesheet() throws EncryptedDocumentException, IOException, InterruptedException {
//
//		dashboard = new DashBoard(driver);
//		timesheet = new Timesheet(driver);
//		dashboard.timesheets().click();
//		String empName = ReadFromExcel.single(".\\src\\test\\resources\\Book1.xlsx", 1, 0);
//		timesheet.employeeName().sendKeys(empName);
//		Thread.sleep(3000);
//		Actions act = new Actions(driver);
//		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
//		Assert.assertTrue(timesheet.viewButton().isDisplayed());
//		timesheet.viewButton().click();
//	}
//
//	@Test(priority = 11, enabled = false)
//	public void dashboardReload() {
//		driver.navigate().refresh();
//		dashboard = new DashBoard(driver);
//		Assert.assertTrue(dashboard.assignLeave().isDisplayed());
//	}
//
//	@Test(priority = 12, enabled = false)
//	public void assignLeaveVisible() {
//		dashboard = new DashBoard(driver);
//		assignLeave = new AssignLeave(driver);
//		Assert.assertTrue(dashboard.assignLeave().isDisplayed());
//	}
//
//	@Test(priority = 13, enabled = false)
//	public void applyLeaveVisible() {
//		dashboard = new DashBoard(driver);
//		applyLeave = new ApplyLeave(driver);
//		Assert.assertTrue(dashboard.applyLeave().isDisplayed());
//	}
//
//	@Test(priority = 14, enabled = false)
//	public void leaveListVisible() {
//		dashboard = new DashBoard(driver);
//		leaveList = new LeaveList(driver);
//		Assert.assertTrue(dashboard.leaveList().isDisplayed());
//	}
//
//	@Test(priority = 15, enabled = false)
//	public void timesheetVisible() {
//		dashboard = new DashBoard(driver);
//		timesheet = new Timesheet(driver);
//		Assert.assertTrue(dashboard.timesheets().isDisplayed());
//	}
//
//	@Test(priority = 16, enabled = false)
//	public void assignLeaveDateEntry() throws EncryptedDocumentException, IOException {
//
//		dashboard = new DashBoard(driver);
//		assignLeave = new AssignLeave(driver);
//		dashboard.assignLeave().click();
//		String fromdate = ReadFromExcel.single("Sheet5", 1, 1);
//		assignLeave.fromDate().sendKeys(fromdate);
//		assignLeave.toDate().click();
//		Assert.assertTrue(assignLeave.toDate().isDisplayed());
//	}
//
//	@Test(priority = 17, enabled = false)
//	public void applyLeaveDateEntry() throws EncryptedDocumentException, IOException {
//		dashboard = new DashBoard(driver);
//		applyLeave = new ApplyLeave(driver);
//		dashboard.applyLeave().click();
//		String fromdate = ReadFromExcel.single("Sheet5", 1, 1);
//		applyLeave.fromDate().sendKeys(fromdate);
//		applyLeave.toDate().click();
//		Assert.assertTrue(applyLeave.toDate().isDisplayed());
//	}
//
//	@Test(priority = 18, enabled = false)
//	public void leaveListDateFields() {
//		dashboard = new DashBoard(driver);
//		leaveList = new LeaveList(driver);
//		dashboard.leaveList().click();
//		Assert.assertTrue(leaveList.fromDate().isDisplayed());
//		Assert.assertTrue(leaveList.toDate().isDisplayed());
//	}
//
//	@Test(priority = 19, enabled = false)
//	public void timesheetInputEnabled() {
//		dashboard = new DashBoard(driver);
//		timesheet = new Timesheet(driver);
//		dashboard.timesheets().click();
//		Assert.assertTrue(timesheet.employeeName().isEnabled());
//	}
//
//	@Test(priority = 20,enabled = false)
//	public void dashboardStability() {
//		dashboard = new DashBoard(driver);
//		Assert.assertTrue(driver.getTitle().length() > 0);
//	}
//	
//	@Test(priority = 21,enabled = false)
//	public void verifyDashBoardLink() {
//		String expectedLink = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
//		
//		// ✅ Wait for URL to stabilize
//		wait.until(ExpectedConditions.urlToBe(expectedLink));
//		
//		String actLink = driver.getCurrentUrl();
//		Assert.assertEquals(actLink, expectedLink, "Expected and actual link is not matching!");
//	}
//	
//	
//	@Test(priority = 22,enabled = false)
//	public void verifyProfileIconDisplayed() {
//		
//		WebElement profileIcon = wait.until(ExpectedConditions.visibilityOf(dashboard.getProfileIcon()));
//		Assert.assertTrue(profileIcon.isDisplayed(), "Profile Icon is not displayed!");
//	}
//
//	// ========== PROFILE DROPDOWN ==========
//
//	
//
//	@Test(priority = 23,enabled = false)
//	public void verifyProfileDropdownVisibility() {
//	
//		WebElement profileIcon = wait.until(ExpectedConditions.elementToBeClickable(dashboard.getProfileIcon()));
//		
//		Actions act = new Actions(driver);
//		act.click(profileIcon).perform();
//
//		
//		WebElement dropdownMenu = wait.until(ExpectedConditions.visibilityOf(dashboard.getDropdownmenu()));
//		Assert.assertTrue(dropdownMenu.isDisplayed(), "Dropdown menu is not visible!");
//
//		
//		List<WebElement> dropdownItems = dashboard.getDropdownitems();
//		for (WebElement item : dropdownItems) {
//			wait.until(ExpectedConditions.visibilityOf(item));
//			Assert.assertTrue(item.isEnabled(), "Dropdown item is not enabled: " + item.getText());
//		}
//	}
//	
//	
//	// ========== QUICK LAUNCH ==========
//
//		@Test(priority = 24,enabled = false)
//		public void verifyQuickLaunchButtonsEnabled() {
//		
//			List<WebElement> buttons = dashboard.getQuickLaunch_buttons();
//			
//			for (WebElement button : buttons) {
//			
//				wait.until(ExpectedConditions.visibilityOf(button));
//				Assert.assertTrue(button.isEnabled(), "Quick launch button is not enabled: " + button.getAttribute("title"));
//			}
//		}
//		
//		
//
//		@Test(priority = 25,enabled = false)
//		public void verifyHelpButtonDisplayed() {
//			
//			WebElement helpBtn = wait.until(ExpectedConditions.visibilityOf(dashboard.getQuestionmark()));
//			Assert.assertTrue(helpBtn.isDisplayed(), "Help button is not displayed!");
//		}
//
//		@Test(priority = 26,enabled = false)
//		public void verifyHelpButtonEnabaled() {
//			
//			WebElement helpBtn = wait.until(ExpectedConditions.visibilityOf(dashboard.getQuestionmark()));
//			Assert.assertTrue(helpBtn.isEnabled(), "Help button is not enabled!");
//		}
//
//		@Test(priority = 27,enabled = false)
//		public void verifyUpgradeButtonDisplayed() {
//			
//			WebElement upgradeBtn = wait.until(ExpectedConditions.visibilityOf(dashboard.getUpgrade()));
//			Assert.assertTrue(upgradeBtn.isDisplayed(), "Upgrade button is not visible");
//		}
//
//		@Test(priority = 28,enabled = false)
//		public void verifyUpgradeButtonEnabled() {
//			
//			WebElement upgradeBtn = wait.until(ExpectedConditions.elementToBeClickable(dashboard.getUpgrade()));
//			Assert.assertTrue(upgradeBtn.isEnabled(), "Upgrade button is not enabled");
//		}
//		
//		
//		
//		@Test(priority = 29,enabled = false)
//		public void logoVerify() {
//			SoftAssert sa = new SoftAssert();
//			
//			
//			WebElement logo = wait.until(ExpectedConditions.visibilityOf(dashboard.getLogo()));
//			sa.assertTrue(logo.isDisplayed(), "Logo is not displayed");
//			
//			sa.assertAll();
//		}
//		
//		@Test(priority = 30,enabled = false)
//		public void navbarVerify() {
//			SoftAssert sa = new SoftAssert();
//			
//			
//			WebElement navbar = wait.until(ExpectedConditions.visibilityOf(dashboard.getNavbar()));
//			sa.assertTrue(navbar.isDisplayed(), "Navbar is not displayed!");
//			
//			sa.assertAll();
//		}
//		
//		@Test(priority = 31,enabled = false)
//		public void footerVerify() {
//			SoftAssert sa = new SoftAssert();
//			
//			
//			WebElement footer = wait.until(ExpectedConditions.visibilityOf(dashboard.getFooter()));
//			sa.assertTrue(footer.isDisplayed(), "Footer is not displayed");
//			
//			sa.assertAll();
//		}

}
