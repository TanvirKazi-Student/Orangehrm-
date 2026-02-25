package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeaveList {

	@FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[1]")
	private WebElement fromDate;

	@FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[2]")
	private WebElement toDate;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement searchBtn;

	@FindBy(xpath = "//button[text()=' Reset ']")
	private WebElement resetBtn;

	public LeaveList(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement fromDate() {
		return fromDate;
	}

	public WebElement toDate() {
		return toDate;
	}

	public WebElement searchButton() {
		return searchBtn;
	}

	public WebElement resetButton() {
		return resetBtn;
	}
}
