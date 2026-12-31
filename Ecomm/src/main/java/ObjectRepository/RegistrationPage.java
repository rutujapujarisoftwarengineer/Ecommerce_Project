package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage {

    public RegistrationPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "fullname")
    private WebElement fullName;

    @FindBy(id = "email")
    private WebElement email;

    @FindBy(id = "contactno")
    private WebElement contact;

    @FindBy(id = "password")
    private WebElement password;

    @FindBy(id = "confirmpassword")
    private WebElement confirmPassword;

    @FindBy(id = "submit")
    private WebElement registerButton;

    public boolean registerUser(String name, String email2,
            String contact2, String password2,
            String confirmPassword2) {

        fullName.clear();
        fullName.sendKeys(name);

        email.clear();
        email.sendKeys(email2);

        contact.clear();
        contact.sendKeys(contact2);

        password.clear();
        password.sendKeys(password2);

        confirmPassword.clear();
        confirmPassword.sendKeys(confirmPassword2);

        if (registerButton.isEnabled()) {
            registerButton.click();
            return true;
        }

        return false;
    }
}