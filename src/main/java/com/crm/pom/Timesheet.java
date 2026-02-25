package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Timesheet {

	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	private WebElement empName;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement viewBtn;

	public Timesheet(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement employeeName() {
		return empName;
	}

	public WebElement viewButton() {
		return viewBtn;
	}
}
