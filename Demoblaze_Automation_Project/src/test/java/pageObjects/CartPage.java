package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

WebDriver driver;

public CartPage(WebDriver driver) {

this.driver=driver;

}

By cart=By.id("cartur");
By placeOrder=By.xpath("//button[text()='Place Order']");

public void openCart() {

driver.findElement(cart).click();

}

public void clickPlaceOrder() {

driver.findElement(placeOrder).click();

}

}