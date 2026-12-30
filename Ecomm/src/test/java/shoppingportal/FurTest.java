package shoppingportal;

import ObjectRepository.FurniturePage;
import genericUtility.FileUtility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
public class FurTest 
{
    @Test
   public void furnitureMethod() {
        FileUtility fu = new FileUtility();
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(fu.getDataFromProperty("url"));
            FurniturePage fp = new FurniturePage(driver);
            
            // Click on Furniture
            fp.getFurnitureBtn().click();
            
            // Click on Beds
            fp.getBedsBtn().click();
            
            // Add Beds product to cart
            fp.getAddToCartBtn().click();

            // Handle popup
            Alert alt = driver.switchTo().alert();
            System.out.println(alt.getText());
            alt.accept();

            // Click on Furniture again
            fp.getFurnitureBtn().click();

            // Click on Sofas
            fp.getSofasBtn().click();

            // Add Sofas product to cart
            fp.getAddToCartBtn().click();

            driver.switchTo().alert().accept();

            // Click on Furniture again
            fp.getFurnitureBtn().click();

            // Click on Dining Tables
            fp.getDiningTablesBtn().click();

            // Add Dining Tables product to cart
            fp.getAddToCartBtn().click();

            driver.switchTo().alert().accept();

        }
        finally {
            driver.quit();
        }
    }
}
