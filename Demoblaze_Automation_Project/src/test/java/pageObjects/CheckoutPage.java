package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

WebDriver driver;

public CheckoutPage(WebDriver driver) {

this.driver=driver;

}

public void fillDetails() {

driver.findElement(By.id("name")).sendKeys("Adarsh");
driver.findElement(By.id("country")).sendKeys("India");
driver.findElement(By.id("city")).sendKeys("Mumbai");
driver.findElement(By.id("card")).sendKeys("123456789");
driver.findElement(By.id("month")).sendKeys("12");
driver.findElement(By.id("year")).sendKeys("2026");

}

public void purchase() {

driver.findElement(By.xpath("//button[text()='Purchase']")).click();

}

}