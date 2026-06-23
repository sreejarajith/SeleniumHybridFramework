package com.Sreeja.SaucedemoPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SauceDemoLoginPage {
	WebDriver driver;
	public SauceDemoLoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css="[id='user-name']")
	WebElement userName;
	@FindBy(css="[id='password']")
	WebElement password;
	@FindBy(css= "[id='login-button']")
	WebElement loginButton;
	public void loginAction(String uname, String pwd) {

        userName.clear();
        userName.sendKeys(uname);

        password.clear();
        password.sendKeys(pwd);

        loginButton.click();
    }
}

