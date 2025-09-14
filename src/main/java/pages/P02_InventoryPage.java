package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static util.Utility.getUniqueRandomInts;
import static util.Utility.trimFirstCharAndParse;

public class P02_InventoryPage extends PageBase {

    public P02_InventoryPage(WebDriver driver) {
        super(driver);
    }

    //Locators

    private final By cartButton = By.className("fa-shopping-cart");

    private List<Integer> selectedIndexes = new ArrayList<>();
    private Map<Integer, Double> productPrices = new HashMap<>();
    private double totalPrice = 0.0;

    public P02_InventoryPage selectRandomProducts(int products) throws InterruptedException {
        List<WebElement> addButtons = driver.findElements(By.xpath("//button[@class='btn_primary btn_inventory']"));
        selectedIndexes = getUniqueRandomInts(products);  // store selected indexes

        for (int i = 0; i < products; i++) {
            int index = selectedIndexes.get(i) - 1; // adjust for 0-based index
            addButtons.get(index).click();

            Thread.sleep(2000);

            // save price for each selected product (store in map)
            double price = trimFirstCharAndParse(
                    driver.findElement(By.xpath("(//div[@class='inventory_item_price'])[" + (index + 1) + "]")).getText()
            );
            productPrices.put(index, price);
            totalPrice += price;
        }

        System.out.println("Total price after adding: " + totalPrice);
        return this;
    }

    public P02_InventoryPage removeSelectedProducts() throws InterruptedException {
        List<WebElement> removeButtons = driver.findElements(By.xpath("//button[@class='btn_secondary btn_inventory']"));

        for (int index : selectedIndexes) {
            WebElement removeButton = removeButtons.get(index);
            removeButton.click();

            Thread.sleep(2000);

            // subtract price directly from map
            if (productPrices.containsKey(index)) {
                totalPrice -= productPrices.get(index);
            }
        }

        System.out.println("Total price after removal: " + totalPrice);

        // clear list & map after removal
        selectedIndexes.clear();
        productPrices.clear();
        return this;
    }

    public P02_InventoryPage viewCartProducts() throws InterruptedException {
        // Step 1: Click the cart icon (top-right)
        WebElement cartIcon = driver.findElement(By.className("shopping_cart_link"));
        cartIcon.click();

        Thread.sleep(2000);

        // Step 2: Get all product names in cart
        List<WebElement> cartProducts = driver.findElements(By.className("inventory_item_name"));

        System.out.println("Products currently in the cart:");
        for (WebElement product : cartProducts) {
            System.out.println(" - " + product.getText());
        }

        // Step 3 (optional): Get prices too
        List<WebElement> cartPrices = driver.findElements(By.className("inventory_item_price"));
        System.out.println("Product prices in cart:");
        for (WebElement price : cartPrices) {
            System.out.println(" - " + price.getText());
        }

        return this;
    }

    public P02_InventoryPage sortProducts(String sortOption) {
        // sortOption should be one of: "az", "za", "lohi", "hilo"

        WebElement sortDropdown = driver.findElement(By.className("product_sort_container"));
        Select select = new Select(sortDropdown);
        select.selectByValue(sortOption);

        System.out.println("✅ Products sorted by option: " + sortOption);
        return this;
    }

    public void clickCartButton(){
        this.driver.findElement(cartButton).click();
    }
}
