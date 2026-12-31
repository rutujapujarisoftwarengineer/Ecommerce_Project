package com.client.shoppingportal;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.ShoppingApp.ObjectRepository.LoginPage;
import com.ShoppingApp.genericUtility.BaseClass;
import com.ShoppingApp.genericUtility.FileUtility;

public class LoginTest extends BaseClass{
	
	
	@Test
	public void login() {
		
		LoginPage lp = new LoginPage(driver);
		
		WebElement email = lp.getemailTF();
		email.sendKeys("anuj.lpu1@gmail.com");
		
		WebElement password = lp.getPasswordTF();
		password.sendKeys("Test@123");
		
		lp.getLoginBtn().click();
		
		
	}
}
