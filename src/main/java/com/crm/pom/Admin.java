package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin {

	@FindBy(xpath = "//h5[text()='System Users']")
	private WebElement systemUsersHeading;

	@FindBy(xpath = "//label[text()='Username']/following::input[1]")
	private WebElement usernameSearchTB;

	@FindBy(xpath = "//div[@class='oxd-select-wrapper']")
	private WebElement userRoleDropdown;

	@FindBy(xpath = "//div[@class=\"oxd-autocomplete-text-input oxd-autocomplete-text-input--active\"]")
	private WebElement employeeNameTB;

	@FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[2]")
	private WebElement statusDropdown;

	@FindBy(xpath = "//button[@type=\"submit\"]")
	private WebElement searchButton;

	@FindBy(xpath = "//button[normalize-space()='Reset']")
	private WebElement resetButton;

	@FindBy(xpath = "//button[normalize-space()='Add']")
	private WebElement addButton;

	@FindBy(xpath = "(//span[contains(@class,\"oxd-text\")])[13]")
	private WebElement recordFoundText;

	@FindBy(xpath = "//button[.//i[contains(@class,'bi-trash')]]")
	private WebElement deleteIcon;

	@FindBy(xpath = "//i[contains(@class,\"oxd-icon bi-pencil-fill\")]")
	private WebElement editIcon;

	@FindBy(xpath = "//i[@class=\"oxd-icon bi-check oxd-checkbox-input-icon\"]")
	private WebElement selectCheckbox;

	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement addPluse;

	@FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[1]")
	private WebElement addUserRoleDropdown;

	@FindBy(xpath = "//label[text()='Employee Name']/following::input[1]")
	private WebElement addEmployeeNameTB;

	@FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[2]")
	private WebElement addStatusDropdown;

	@FindBy(xpath = "(//input[@type='password'])[1]")
	private WebElement passwordTB;

	@FindBy(xpath = "//label[text()='Username']/following::input[1]")
	private WebElement addUsernameTB;

	@FindBy(xpath = "(//input[@type='password'])[2]")
	private WebElement confirmPasswordTB;

	@FindBy(xpath = "//button[@type='submit' and normalize-space()='Save']")
	private WebElement saveButton;

	@FindBy(xpath = "//button[@type='button' and contains(normalize-space(),'Cancel')]")
	private WebElement cancelButton;

	@FindBy(xpath = "//h6[text()='Add User']")
	private WebElement addUserHeading;

	public Admin(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// ===== Getter Methods =====

	public WebElement getSystemUsersHeading() {
		return systemUsersHeading;
	}

	public WebElement getUsernameSearchTB() {
		return usernameSearchTB;
	}

	public WebElement getUserRoleDropdown() {
		return userRoleDropdown;
	}

	public WebElement getEmployeeNameTB() {
		return employeeNameTB;
	}

	public WebElement getStatusDropdown() {
		return statusDropdown;
	}

	public WebElement getSearchButton() {
		return searchButton;
	}

	public WebElement getResetButton() {
		return resetButton;
	}

	public WebElement getAddButton() {
		return addButton;
	}

	public WebElement getRecordFoundText() {
		return recordFoundText;
	}

	public WebElement getDeleteIcon() {
		return deleteIcon;
	}

	public WebElement getEditIcon() {
		return editIcon;
	}

	public WebElement getSelectCheckbox() {
		return selectCheckbox;
	}

	public WebElement getAddPluse() {
		return addPluse;
	}

	public WebElement getAddUserRoleDropdown() {
		return addUserRoleDropdown;
	}

	public WebElement getAddEmployeeNameTB() {
		return addEmployeeNameTB;
	}

	public WebElement getAddStatusDropdown() {
		return addStatusDropdown;
	}

	public WebElement getPasswordTB() {
		return passwordTB;
	}

	public WebElement getAddUsernameTB() {
		return addUsernameTB;
	}

	public WebElement getConfirmPasswordTB() {
		return confirmPasswordTB;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	public WebElement getCancelButton() {
		return cancelButton;
	}

	public WebElement getAddUserHeading() {
		return addUserHeading;
	}
}