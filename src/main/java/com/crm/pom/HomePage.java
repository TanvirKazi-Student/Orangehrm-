package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	@FindBy(className = "oxd-userdropdown-tab")
	private WebElement profile_icon;

	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logout;

	@FindBy(xpath = "//h6[text()='Dashboard']")
	private WebElement dashboardHeading;

	@FindBy(xpath = "//button[contains(@class,'upgrade-button')]")
	private WebElement upgradeButton;

	@FindBy(xpath = "//i[contains(@class,'oxd-icon bi-question')]")
	private WebElement helpIcon;

	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement adminMenu;

	@FindBy(xpath = "//span[text()='PIM']")
	private WebElement pimMenu;

	@FindBy(xpath = "//span[text()='Leave']")
	private WebElement leaveMenu;

	@FindBy(xpath = "//span[text()='Time']")
	private WebElement timeMenu;

	@FindBy(xpath = "//span[text()='Recruitment']")
	private WebElement recruitmentMenu;

	@FindBy(xpath = "//span[text()='My Info']")
	private WebElement myInfoMenu;

	@FindBy(xpath = "//span[text()='Performance']")
	private WebElement performanceMenu;

	@FindBy(xpath = "//span[text()='Dashboard']")
	private WebElement dashboardMenu;

	@FindBy(xpath = "//span[text()='Directory']")
	private WebElement directoryMenu;

	@FindBy(xpath = "//span[text()='Maintenance']")
	private WebElement MaintenanceMenu;

	@FindBy(xpath = "//span[text()='Claim']")
	private WebElement ClaimMenu;

	@FindBy(xpath = "//span[text()='Buzz']")
	private WebElement BuzzMenu;

	@FindBy(xpath = "//input[@placeholder='Search']")
	private WebElement searchBox;

	@FindBy(xpath = "//p[text()='My Actions']")
	private WebElement myActionsCard;

	@FindBy(xpath = "//p[contains(text(),'Timesheet to Approve')]")
	private WebElement timesheetApprove;

	@FindBy(xpath = "//p[contains(text(),'Pending Self Review')]")
	private WebElement pendingReview;

	@FindBy(xpath = "//p[contains(text(),'Candidate to Interview')]")
	private WebElement candidateInterview;

	@FindBy(xpath = "//img[contains(@alt,'client')]")
	private WebElement companyLogo;

	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getProfileIcon() {
		return profile_icon;
	}

	public WebElement getLogout() {
		return logout;
	}

	public WebElement getDashboardHeading() {
		return dashboardHeading;
	}

	public WebElement getUpgradeButton() {
		return upgradeButton;
	}

	public WebElement getHelpIcon() {
		return helpIcon;
	}

	public WebElement getAdminMenu() {
		return adminMenu;
	}

	public WebElement getPimMenu() {
		return pimMenu;
	}

	public WebElement getLeaveMenu() {
		return leaveMenu;
	}

	public WebElement getTimeMenu() {
		return timeMenu;
	}

	public WebElement getRecruitmentMenu() {
		return recruitmentMenu;
	}

	public WebElement getMyInfoMenu() {
		return myInfoMenu;
	}

	public WebElement getPerformanceMenu() {
		return performanceMenu;
	}

	public WebElement getDashboardMenu() {
		return dashboardMenu;
	}

	public WebElement getDirectoryMenu() {
		return directoryMenu;
	}

	public WebElement getMaintenanceMenu() {
		return MaintenanceMenu;
	}

	public WebElement getClaimMenu() {
		return ClaimMenu;
	}

	public WebElement getBuzzMenu() {
		return BuzzMenu;
	}

	public WebElement getSearchBox() {
		return searchBox;
	}

	public WebElement getMyActionsCard() {
		return myActionsCard;
	}

	public WebElement getTimesheetApprove() {
		return timesheetApprove;
	}

	public WebElement getPendingReview() {
		return pendingReview;
	}

	public WebElement getCandidateInterview() {
		return candidateInterview;
	}

	public WebElement getCompanyLogo() {
		return companyLogo;
	}

}
