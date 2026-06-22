package testCases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import baseClass.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import utilities.Helper;
import utilities.ReadConfig;

public class TC_AddToCartLogout extends BaseClass {

@Test(priority=2)

public void addCart() throws InterruptedException {

ReadConfig rc=new ReadConfig();

LoginPage lp=new LoginPage(driver);

lp.clickLoginLink();
Helper.waitTime();
Thread.sleep(2000);
lp.setUsername(rc.getUserName());
Thread.sleep(2000);
lp.setPassword(rc.getPassword());
Thread.sleep(2000);
lp.clickLoginButton();
Thread.sleep(2000);
Helper.waitTime();

HomePage hp=new HomePage(driver);
Thread.sleep(2000);
hp.addSamsung();

WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));

wait.until(ExpectedConditions.alertIsPresent());
Thread.sleep(2000);
driver.switchTo().alert().accept();

Thread.sleep(2000);
lp.clickLogout();

}

}