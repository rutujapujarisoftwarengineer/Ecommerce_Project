package com.ShoppingApp.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ElectronicsPage {

	public ElectronicsPage(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[contains(text(),'Mobile Accessories')]")
	private WebElement mobileAcc;

	public WebElement getMobileAcc() {
		return mobileAcc;
	}
	
	@FindBy(linkText = "Affix Back Cover for Mi Redmi Note 4")
	private WebElement sampleMob;
	public WebElement getSampleMob() {
		return sampleMob;
	}

	@FindBy(xpath = "//button[text() = 'Add to cart']")
	private WebElement addToCart;
	public WebElement getAddToCartButton() {
		return addToCart;
	}
}
