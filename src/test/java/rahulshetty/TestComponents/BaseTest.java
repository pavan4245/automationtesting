package rahulshetty.TestComponents;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshetty.pageObjects.LoginPage;

public class BaseTest {
public WebDriver driver;
public LoginPage lp;
public WebDriver DriverInitialization() throws IOException {
	FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\rahulshetty\\resources\\data.properties");
	Properties prop = new Properties();
	prop.load(fis);
	String bname =prop.getProperty("browser");
	if(bname.contains("chrome")) {
		WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver();
	}
	else if(bname.contains("firefox")) {
		WebDriverManager.firefoxdriver().setup();
		 driver = new FirefoxDriver();
	}
	else if(bname.contains("edge")) {
		WebDriverManager.edgedriver().setup();
		 driver = new EdgeDriver();
	}
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	return driver;
}
public LoginPage launchapplication() throws IOException {
	driver=DriverInitialization();
	lp=new LoginPage(driver);
	lp.goTo();
	return lp;
}

}
