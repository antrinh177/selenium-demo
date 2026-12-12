package base;

import org.testng.annotations.AfterMethod;

import org.testng.annotations.BeforeMethod;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseTest {
	
	public static WebDriver driver;
	public static Properties prop = new Properties();
	public static Properties loc = new Properties();
	public static FileReader config_fr;
	public static FileReader locator_fr;
	public static final Logger log = LogManager.getLogger(BaseTest.class);
	
	@BeforeMethod(alwaysRun = true)
	public void setUp() throws IOException {
		
		if(driver==null) {
			log.info("Loading configuration files");
			config_fr = new FileReader(System.getProperty("user.dir") + "/src/test/resources/configfiles/config.properties");
			locator_fr = new FileReader(System.getProperty("user.dir") + "/src/test/resources/configfiles/locators.properties");
			
			prop.load(config_fr);
			loc.load(locator_fr);
			log.info("Configuration files loaded successfully");
		}
		
		if(prop.getProperty("browser").equalsIgnoreCase("chrome")) {
			log.info("Setting up ChromeDriver");
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		} 
		
		else if(prop.getProperty("browser").equalsIgnoreCase("firefox")) {
			log.info("Setting up FirefoxDriver");
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		}
		
		driver.get(prop.getProperty("testurl"));
		log.info("Navigated to: {}", prop.getProperty("testurl"));
		
	}
	
	@AfterMethod(alwaysRun = true)
	public void tearDown( ) {
		
		driver.quit();
		log.info("Teardown completed");
		
	}

}
