package com.client.shoppingportal;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.ShoppingApp.ObjectRepository.LoginPage;
import com.ShoppingApp.ObjectRepository.RegistrationPage;
import com.ShoppingApp.genericUtility.BaseClass;
import com.ShoppingApp.genericUtility.ExcelUtility;
import com.ShoppingApp.genericUtility.FileUtility;

public class RegistrationTest extends BaseClass{
	@Test
    public void registerOrLoginUser() throws Exception {

        String userName = System.getProperty("username");

        Object[][] data = ExcelUtility.getExcelData();

        boolean userFound = false;

        for (int i = 0; i < data.length; i++) {

            String name = data[i][0].toString();

            if (name.toLowerCase().startsWith(userName.toLowerCase())) {

                userFound = true;

                String email = data[i][1].toString();
                String contact = data[i][2].toString();
                String password = data[i][3].toString();
                String confirmPassword = data[i][4].toString();

                System.out.println("==========================");
                System.out.println("Selected User: " + name);

                RegistrationPage rp = new RegistrationPage(driver);

                // Registration process
                boolean registerClicked = rp.registerUser(
                        name, email, contact, password, confirmPassword);

                if (registerClicked) {

                    System.out.println(name +
                            " is Not Registered. Please Register First.");

                    System.out.println("Registration Details:");
                    System.out.println("Name: " + name);
                    System.out.println("Email: " + email);
                    System.out.println("Contact: " + contact);

                    try {
                        WebDriverWait regWait =
                                new WebDriverWait(driver, Duration.ofSeconds(10));

                        Alert alert = regWait.until(
                                ExpectedConditions.alertIsPresent());

                        String message = alert.getText();
                        alert.accept();

                        if (message.toLowerCase().contains("success")) {
                            System.out.println(name +
                                    " Registered Successfully.");
                        } else {
                            System.out.println("Registration Failed: " + message);
                            return;
                        }

                    } catch (TimeoutException e) {
                        System.out.println(
                                "Registration response not found. Please verify application.");
                        return;
                    }

                } else {

                    System.out.println(name +
                            " is Already Registered. Please Login.");
                }

                // Login process
                FileUtility fu = new FileUtility();
                String url = fu.getDataFromProperty("url");

                driver.get(url);

                System.out.println("--------------------------");
                System.out.println("Login Details:");
                System.out.println("Name: " + name);
                System.out.println("Email: " + email);
                System.out.println("Password: ****");

                LoginPage lp = new LoginPage(driver);

                lp.loginToApp(email, password);
                WebDriverWait wait =
                        new WebDriverWait(driver, Duration.ofSeconds(10));

                try {
                    wait.until(
                            ExpectedConditions.urlContains("my-cart.php"));

                    System.out.println(name +
                            " Logged In Successfully.");

                } catch (TimeoutException e) {

                    System.out.println(name + " Login Failed.");
                }

                break;
            }
        }

        if (!userFound) {
            System.out.println("User not found in Excel.");
        }
    }

}
