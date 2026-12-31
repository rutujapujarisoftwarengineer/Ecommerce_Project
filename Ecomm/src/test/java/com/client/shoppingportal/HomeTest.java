package com.client.shoppingportal;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.ShoppingApp.ObjectRepository.Homepage;
import com.ShoppingApp.genericUtility.BaseClass;

public class HomeTest extends BaseClass {
	
	@Test
	public void home() throws InterruptedException {
		 
		  Homepage hp = new Homepage(driver);

	        WebElement homePage = hp.getHomePage();

	        homePage.click();
	        Thread.sleep(2000);
	}
	
	

}
