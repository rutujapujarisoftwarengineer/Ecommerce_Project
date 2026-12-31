package com.ShoppingApp.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ShoppingApp.genericUtility.FileUtility;

public class LoginPage 
{
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Login")
	private WebElement loginLink;
	public WebElement getLoginLink() {
		return loginLink;
	}
	
	@FindBy(name = "email")
	private WebElement emailTF;
	public WebElement getemailTF()
	{
		return emailTF;
	}
	
	@FindBy(id="exampleInputPassword1")
	private WebElement passwordTF;
	public WebElement getPasswordTF()
	{
		return passwordTF;
	}
	
	@FindBy(name="login")
	private WebElement loginBtn;
	public WebElement getLoginBtn()
	{
		return loginBtn;
	}
	
	public void loginToApp() {
		FileUtility fu=new FileUtility();
		emailTF.sendKeys(fu.getDataFromProperty("email"));
		passwordTF.sendKeys(fu.getDataFromProperty("password"));
		loginBtn.click();
	}
	
}
