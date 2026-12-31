package shoppingportal;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import ObjectRepository.LoginPage;
import ObjectRepository.LogoutPage;

public class LoginTest extends BaseClass {

    @Test
    public void loginTest() throws Exception {

        String userName = System.getProperty("user");

        System.out.println("CMD User: " + userName);

        Object[][] data = ExcelUtility.getExcelData();

        boolean userFound = false;
        String name = "";

        for (int i = 0; i < data.length; i++) {

            name = data[i][0].toString();

            if (name.equalsIgnoreCase(userName)) {

                String email = data[i][1].toString();
                String password = data[i][3].toString();

                System.out.println("Login User: " + name);
                System.out.println("Login Email: " + email);

                LoginPage lp = new LoginPage(driver);
                lp.loginToApp(email, password);

                userFound = true;
                break;
            }
        }

        if (!userFound) {
            throw new RuntimeException(
                "User not found in Excel: " + userName);
        }

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            wait.until(ExpectedConditions.urlContains("my-cart.php"));

            System.out.println(name + " Logged In Successfully.");

            LogoutPage logout = new LogoutPage(driver);
            logout.logoutFromApp();

            System.out.println(name + " Logged Out Successfully.");

        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println(name + " Login Failed.");
        }
    }
}