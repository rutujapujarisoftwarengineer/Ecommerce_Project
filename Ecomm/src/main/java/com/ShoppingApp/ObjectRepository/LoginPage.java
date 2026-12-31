package com.ShoppingApp.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ShoppingApp.genericUtility.FileUtility;

public class LoginPage 
{

    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="exampleInputEmail1")
    private WebElement emailTF;

    @FindBy(id="exampleInputPassword1")
    private WebElement passwordTF;

    @FindBy(name="login")
    private WebElement loginBtn;

    public void loginToApp(String email, String password) {

        emailTF.sendKeys(email);
        passwordTF.sendKeys(password);
        loginBtn.click();
    }

}
