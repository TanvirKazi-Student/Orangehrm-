package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AssignLeave {

    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement empName;

    @FindBy(css = ".oxd-select-text")
    private WebElement leaveType;
    
    @FindBy(xpath = "//span[text()='CAN - FMLA']")
    private WebElement leaveTypeOption;

    @FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[1]")
    private WebElement fromDate;

    @FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[2]")
    private WebElement toDate;

    @FindBy(xpath = "//button[text()=' Assign ']")
    private WebElement assignBtn;

    public AssignLeave(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public WebElement empName() {
        return empName;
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

    public WebElement assignBtn() {
        return assignBtn;
    }
    
    public WebElement leaveTypeOption()
    {
    	   return leaveTypeOption;
    }
}
