package com.client.shoppingportal;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.ShoppingApp.ObjectRepository.ElectronicsPage;
import com.ShoppingApp.ObjectRepository.Homepage;
import com.ShoppingApp.genericUtility.BaseClass;

public class ElectronicsTest extends BaseClass{
	
	@Test
	public void electronicsTest() throws InterruptedException {
		 
		Homepage hp = new Homepage(driver);
		WebElement eleLink = hp.getElectronicsLink();
		eleLink.click();
		Thread.sleep(2000);
		
		ElectronicsPage ep = new ElectronicsPage(driver);
		ep.getMobileAcc().click();
		Thread.sleep(3000);
		WebElement mob = ep.getSampleMob();
		ep.getAddToCartButton().click();
		Thread.sleep(2000);
	}
	
	
	

}
