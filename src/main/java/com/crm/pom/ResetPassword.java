package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ResetPassword {

	@FindBy(name = "username")
	private WebElement forgotUsername;

	@FindBy(xpath = "//button[text()=' Reset Password ']")
	private WebElement resetBtn;

	@FindBy(xpath = "//h6[contains(text(),'')]")
	private WebElement resetSuccessMsg;

	@FindBy(xpath = "//button[text()=' Cancel ']")
	private WebElement cancelBtn;

	public ResetPassword(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getForgotUsername() {
		return forgotUsername;
	}

	public WebElement getResetBtn() {
		return resetBtn;
	}

	public WebElement getResetSuccessMsg() {
		return resetSuccessMsg;
	}

	public WebElement getCancelBtn() {
		return cancelBtn;
	}
}
