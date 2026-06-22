package testCases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import baseClass.BaseClass;
import pageObjects.CartPage;
import pageObjects.CheckoutPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import utilities.Helper;
import utilities.ReadConfig;

public class TC_PlaceOrder extends BaseClass {

@Test(priority=3)

public void placeOrder() throws InterruptedException {

ReadConfig rc=new ReadConfig();

LoginPage lp=new LoginPage(driver);

lp.clickLoginLink();

Helper.waitTime();

lp.setUsername(rc.getUserName());
lp.setPassword(rc.getPassword());
lp.clickLoginButton();
//lp.clickLoginButton();

Thread.sleep(3000);
Helper.waitTime();

HomePage hp=new HomePage(driver);

hp.addSamsung();

WebDriverWait wait =
new WebDriverWait(driver, Duration.ofSeconds(10));

wait.until(ExpectedConditions.alertIsPresent());

driver.switchTo().alert().accept();

CartPage cp=new CartPage(driver);

cp.openCart();
Thread.sleep(5000);
Helper.waitTime();

cp.clickPlaceOrder();
Thread.sleep(5000);
CheckoutPage chk=new CheckoutPage(driver);

chk.fillDetails();
Thread.sleep(5000);
chk.purchase();
Thread.sleep(5000);
}

}