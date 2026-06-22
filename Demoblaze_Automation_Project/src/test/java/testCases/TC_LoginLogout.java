package testCases;

import org.testng.annotations.Test;

import baseClass.BaseClass;
import pageObjects.LoginPage;
import utilities.ReadConfig;
import utilities.Helper;

public class TC_LoginLogout extends BaseClass {

@Test(priority=1)

public void loginLogout() throws InterruptedException {

ReadConfig rc=new ReadConfig();

LoginPage lp=new LoginPage(driver);

lp.clickLoginLink();
Thread.sleep(2000);
Helper.waitTime();

lp.setUsername(rc.getUserName());
Thread.sleep(2000);
lp.setPassword(rc.getPassword());
Thread.sleep(2000);
lp.clickLoginButton();
Thread.sleep(2000);
Helper.waitTime();
Thread.sleep(2000);
lp.clickLogout();

}

}