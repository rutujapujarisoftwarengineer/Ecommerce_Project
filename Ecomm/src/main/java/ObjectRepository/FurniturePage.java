
package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FurniturePage {

    public FurniturePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // Furniture category
    @FindBy(xpath = "//a[@href='category.php?cid=5']")
    private WebElement furnitureBtn;

    public WebElement getFurnitureBtn() {
        return furnitureBtn;
    }

    // Beds
    @FindBy(xpath = "//a[@href='sub-category.php?scid=9']")
    private WebElement bedsBtn;

    public WebElement getBedsBtn() {
        return bedsBtn;
    }

    // Sofas
    @FindBy(xpath = "//a[@href='sub-category.php?scid=10']")
    private WebElement sofasBtn;

    public WebElement getSofasBtn() {
        return sofasBtn;
    }

    // Dining Tables
    @FindBy(xpath = "//a[@href='sub-category.php?scid=11']")
    private WebElement diningTablesBtn;

    public WebElement getDiningTablesBtn() {
        return diningTablesBtn;
    }

    // Add to cart
    @FindBy(xpath = "//button[normalize-space()='Add to cart']")
    private WebElement addToCartBtn;

    public WebElement getAddToCartBtn() {
        return addToCartBtn;
    }
}
