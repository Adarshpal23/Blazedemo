package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

WebDriver driver;

public HomePage(WebDriver driver) {

this.driver=driver;

}
public void addSamsung() {

driver.findElement(By.linkText("Samsung galaxy s6")).click();

driver.findElement(By.linkText("Add to cart")).click();

}
//public void addSamsung() {
//
//driver.findElement(By.linkText("Samsung galaxy s6")).click();
//
//driver.findElement(By.xpath("/html/body/div[5]/div/div[2]/div[2]/div/a")).click();
//
//}

}