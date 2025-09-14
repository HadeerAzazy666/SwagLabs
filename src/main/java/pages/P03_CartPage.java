package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P03_CartPage extends PageBase{

    //constructor
    public P03_CartPage(WebDriver driver) {
        super(driver);
    }

    //locator
    private final By checkOutButton = By.className("checkout_button");

    //method
    public void clickCheckOutButton(){
        driver.findElement(checkOutButton).click();
    }
}
