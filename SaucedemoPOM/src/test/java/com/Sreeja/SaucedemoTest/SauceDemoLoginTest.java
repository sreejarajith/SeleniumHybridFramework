package com.Sreeja.SaucedemoTest;

import java.io.IOException;


import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Sreeja.SaucedemoPages.BrowserInitialization;
import com.Sreeja.SaucedemoPages.SauceDemoLoginPage;

import SauceDemoUtilities.ReadDataxlsxFiles;

public class SauceDemoLoginTest extends BrowserInitialization {
	@Test(dataProvider="loginData")
	public void saucedemoTestLogin(String username, String password) {
		SauceDemoLoginPage sdlp = new SauceDemoLoginPage(driver);
		sdlp.loginAction(username, password);
		
	}
	@DataProvider(name = "loginData")
	public Object[][] loginData() throws IOException {
	    return ReadDataxlsxFiles.getExcelData();
	}

}
