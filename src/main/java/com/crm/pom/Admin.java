package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin {

	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement addPluse;

	@FindBy(xpath = "//div[@class='oxd-select-wrapper']")
	private WebElement userRole;

	@FindBy(xpath  = "//div[@class='oxd-autocomplete-text-input oxd-autocomplete-text-input--active']/input[@placeholder='Type for hints...']")
	private WebElement employeeName;

	@FindBy(xpath = "(//div[@class='oxd-select-wrapper'])[2]")
	private WebElement status;

	@FindBy(xpath = "//input[@type='password']")
	private WebElement password;
	
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement username;

	@FindBy(xpath = "(//input[@type='password'])[2]")
	private WebElement confirmPassword;

	@FindBy(xpath = "//button[@type='submit' and text()=' Save ']")
	private WebElement save;

	public Admin(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement addPluse() {
		return addPluse;
	}

	public WebElement userRole() {
		return userRole;
	}

	public WebElement employeeName() {
		return employeeName;
	}

	public WebElement status() {
		return status;
	}

	public WebElement username() {
		return username;
	}

	public WebElement password() {
		return password;
	}

	public WebElement confirmPassword() {
		return confirmPassword;
	}

	public WebElement save() {
		return save;
	}
}
