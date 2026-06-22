package baseClass;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ReadConfig;

public class BaseClass {

public static WebDriver driver;
public Logger logger;
ReadConfig rc = new ReadConfig();

@BeforeClass
public void setup() {

logger=LogManager.getLogger(this.getClass());

WebDriverManager.chromedriver().setup();
driver=new ChromeDriver();

driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

driver.get(rc.getURL());

}

@AfterClass
public void tearDown() {

driver.quit();

}

}