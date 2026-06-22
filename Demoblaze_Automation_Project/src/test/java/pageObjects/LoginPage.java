package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class LoginPage {

WebDriver driver;

By login=By.id("login2");
By username=By.id("loginusername");
By password=By.id("loginpassword");
By btnLogin=By.xpath("//button[text()='Log in']");
By logout=By.id("logout2");

public LoginPage(WebDriver driver) {
this.driver=driver;
}

public void clickLoginLink() {
driver.findElement(login).click();
}

public void setUsername(String uname) {
driver.findElement(username).sendKeys(uname);
}

public void setPassword(String pwd) {
driver.findElement(password).sendKeys(pwd);
}

public void clickLoginButton() {
driver.findElement(btnLogin).click();
}

public void clickLogout() {
driver.findElement(logout).click();
}

}