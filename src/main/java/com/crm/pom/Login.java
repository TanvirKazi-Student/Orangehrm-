package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {

	@FindBy(name = "username")
	private WebElement username;

	@FindBy(css = "input[name='password']")
	private WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement login_button;

	@FindBy(xpath = "//h5[text()='Login']")
	private WebElement loginIcon;

	@FindBy(xpath = "//p[text()='Forgot your password? ']")
	private WebElement forgot_password;

	@FindBy(xpath = "")
	private WebElement youtube;

	@FindBy(xpath = "")
	private WebElement twitter;

	@FindBy(xpath = "")
	private WebElement linkedIn;

	@FindBy(xpath = "")
	private WebElement facebook;

	public Login(WebDriver driver) {
		PageFactory.initElements(driver, this);// PageFactory use to load all the variable inside the Object repository
	}

	public WebElement username() {
		return username;
	}

	public WebElement password() {
		return password;
	}

	public WebElement loginButton() {
		return login_button;
	}

	public WebElement loginIcon() {
		return loginIcon;
	}

	public WebElement forgot_password() {
		return forgot_password;
	}

	public WebElement youtube() {
		return youtube;
	}

	public WebElement twitter() {
		return twitter;
	}

	public WebElement facebook() {
		return facebook;
	}

	public WebElement linkedIn() {
		return linkedIn;
	}
}
