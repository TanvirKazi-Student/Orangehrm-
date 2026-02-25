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
	private WebElement loginHeading;

	@FindBy(xpath = "//p[text()='Forgot your password? ']")
	private WebElement forgot_password;

	@FindBy(xpath = "(//*[@class='st0'])[4]")
	private WebElement youtube;

	@FindBy(xpath = "(//*[@class='st0'])[3]")
	private WebElement twitter;

	@FindBy(xpath = "(//*[@class='st0'])[1]")
	private WebElement linkedIn;

	@FindBy(xpath = "(//*[@class='st0'])[2]")
	private WebElement facebook;

	@FindBy(xpath = "(//img[@alt='orangehrm-logo'])[2]")
	private WebElement orangLogo;

	@FindBy(xpath = "//img[contains(@alt,'company-branding')]")
	private WebElement orangHrmLogo;

	@FindBy(xpath = "//i[@class='oxd-icon bi-person oxd-input-group__label-icon']")
	private WebElement usernameIcon;

	@FindBy(xpath = "//i[@class='oxd-icon bi-key oxd-input-group__label-icon']")
	private WebElement passwordIcon;

	@FindBy(xpath = "//button[text()=' Cancel ']")
	private WebElement cancelBtn;

	@FindBy(xpath = "//button[text()=' Reset Password ']")
	private WebElement resetBtn;

	@FindBy(xpath = "//h6[contains(text(),'Reset Password link sent')]")
	private WebElement resetSuccessMsg;

	public Login(WebDriver driver) {
		PageFactory.initElements(driver, this);// PageFactory use to load all the variable inside the Object repository
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginButton() {
		return login_button;
	}

	public WebElement getLoginHeading() {
		return loginHeading;
	}

	public WebElement getForgotPassword() {
		return forgot_password;
	}

	public WebElement getYoutube() {
		return youtube;
	}

	public WebElement getTwitter() {
		return twitter;
	}

	public WebElement getFacebook() {
		return facebook;
	}

	public WebElement getLinkedIn() {
		return linkedIn;
	}

	public WebElement getOrangeLogo() {
		return orangLogo;
	}

	public WebElement getOrangeHrmLogo() {
		return orangHrmLogo;
	}

	public WebElement getUsernameIcon() {
		return usernameIcon;
	}

	public WebElement getPasswordIcon() {
		return passwordIcon;
	}

	public WebElement getCancelBtn() {
		return cancelBtn;
	}


}
