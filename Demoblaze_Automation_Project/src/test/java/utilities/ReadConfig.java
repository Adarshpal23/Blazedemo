package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {

Properties pro;

public ReadConfig() {

try {

FileInputStream fis=new FileInputStream("./src/test/resources/config.properties");
pro=new Properties();
pro.load(fis);

}
catch(Exception e) {
e.printStackTrace();
}

}

public String getURL() {
return pro.getProperty("baseURL");
}

public String getUserName() {
return pro.getProperty("username");
}

public String getPassword() {
return pro.getProperty("password");
}

}