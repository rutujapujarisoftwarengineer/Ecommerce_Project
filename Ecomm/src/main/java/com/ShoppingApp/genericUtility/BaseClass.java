package com.ShoppingApp.genericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.ShoppingApp.ObjectRepository.Homepage;
import com.ShoppingApp.ObjectRepository.LoginPage;

public class BaseClass {

    public WebDriver driver;
    public static WebDriver sdriver;

    public Homepage hp;

    public WebDriverUtility webUtil = new WebDriverUtility();
    FileUtility fu = new FileUtility();

    @BeforeSuite(alwaysRun = true)
    public void bsConfigM() {
        System.out.println("before suite");
        System.out.println("database connected");
    }

    
    @BeforeClass(alwaysRun = true)
    @Parameters("browser")
    public void bcConfigM(@Optional("chrome")String browser) {

        System.out.println("before class");

        if (browser == null) {
            throw new RuntimeException("Browser parameter is null");
        }

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }
        else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        else {
            throw new RuntimeException("Invalid browser: " + browser);
        }

        sdriver = driver;

        webUtil.maximizeWindow(driver);

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(20));

        driver.get(fu.getDataFromProperty("url"));

        System.out.println("Browser launched successfully");
    }

    @BeforeMethod(alwaysRun = true)
    public void bmConfigM() {

        System.out.println("before method");

        LoginPage lp = new LoginPage(driver);

        Actions act = new Actions(driver);
		
		WebElement loginL = lp.getLoginLink();
		act.moveToElement(loginL).click().perform();

        hp = new Homepage(driver);

        System.out.println("login to app");
    }

    @AfterMethod(alwaysRun = true)
    public void amConfigM() {

        System.out.println("after method");

		/*
		 * if (hp != null && driver != null) {
		 * 
		 * hp.getusermenu().click(); hp.getLogoutBtn().click();
		 * 
		 * System.out.println("logout from app"); }
		 */
    }

    @AfterClass(alwaysRun = true)
    public void acConfigM() {

        System.out.println("after class");

        if (driver != null) {
            driver.quit();
            driver = null;
            sdriver = null;

            System.out.println("close browser");
        }
    }

    @AfterSuite(alwaysRun = true)
    public void asConfigM() {

        System.out.println("after suite");
        System.out.println("database close");
    }
}