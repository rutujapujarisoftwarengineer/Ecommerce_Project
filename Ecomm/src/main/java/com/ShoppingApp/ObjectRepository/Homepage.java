package com.ShoppingApp.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	
	public Homepage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[text() ='Home']")
	private WebElement homePage;
	public WebElement getHomePage()
	{
		return homePage;
	}
	
	@FindBy(xpath = " //a[text() = ' Electronics']")
	private WebElement electronics;
	public WebElement getElectronicsLink() {
		return electronics;
	}
	
}
