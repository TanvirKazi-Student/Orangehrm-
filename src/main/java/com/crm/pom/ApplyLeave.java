package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ApplyLeave {
	@FindBy(css = ".oxd-select-text")
	private WebElement leaveType;

	@FindBy(xpath = "//label[text()='From Date']/../following-sibling::div//input")
	private WebElement fromDate;

	@FindBy(xpath = "//label[text()='To Date']/../following-sibling::div//input")
	private WebElement toDate;

	@FindBy(tagName = "textarea")
	private WebElement comments;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement applyBtn;

	@FindBy(css = ".oxd-form-loader")
	private WebElement loader;

	@FindBy(xpath = "//a[text()='My Leave']")
	private WebElement myLeave;

	@FindBy(xpath = "//a[text()='Apply']")
	private WebElement apply;

	public ApplyLeave(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement leaveType() {
		return leaveType;
	}

	public WebElement fromDate() {
		return fromDate;
	}

	public WebElement toDate() {
		return toDate;
	}

	public WebElement comments() {
		return comments;
	}

	public WebElement applyButton() {
		return applyBtn;
	}

	public WebElement loader() {
		return loader;
	}

	public WebElement myLeave() {
		return myLeave;
	}

	public WebElement apply() {
		return apply;
	}

}
