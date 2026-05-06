package factory;

import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BaseClass{
	
	static WebDriver driver;
	static Properties p;
	static Logger logger;
	
	
	
	@SuppressWarnings("deprecation")
	public static WebDriver initilaizeBrowser() throws IOException {
		
		if (getProperty().getProperty("execution_env").equalsIgnoreCase("remote")) {
			
			DesiredCapabilities caps = new DesiredCapabilities();
			
			//os
			switch((getProperty().getProperty("os").toLowerCase())) {
			case "windows": caps.setPlatform(Platform.WIN11);;break;
			case "mac": caps.setPlatform(Platform.MAC);break;
			case "linux":caps.setPlatform(Platform.LINUX) ;break;
			default: System.out.println("invalid os");return null;
			}
			
			//browser
			switch((getProperty().getProperty("browser").toLowerCase())) {
			case "chrome" : caps.setBrowserName("chrome");break;
			case "safari" : caps.setBrowserName("safari");break;
			case "edge" : caps.setBrowserName("edge");break;
			}
			
			driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), caps);
			
		}else if(getProperty().getProperty("execution_env").equalsIgnoreCase("local")) {
			
			switch((getProperty().getProperty("browser").toLowerCase())) {
			case "chrome": driver = new ChromeDriver(); break;
			case "edge": driver = new EdgeDriver(); break;
			case "firefox": driver = new FirefoxDriver(); break;
			case "safari": driver = new SafariDriver(); break;
			
			}
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
		
		return driver;
	}
	
	public static WebDriver getWebDriver() {
		return driver;
	}
	
	public static Properties getProperty() throws IOException {
		
		FileReader file = new FileReader(System.getProperty("user.dir") + "/src/test/resources/config.properties");
		p = new Properties();
		p.load(file);
		return p;
	}
	
	public static Logger getLogger() {
		logger = LogManager.getLogger(); //log4j
		return logger;
	}
	
	public static String randomeString()
	{
		@SuppressWarnings("deprecation")
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	
	public static String randomeNumber()
	{
		@SuppressWarnings("deprecation")
		String generatedString = RandomStringUtils.randomNumeric(10);
		return generatedString;
	}
	
		
	public static String randomAlphaNumeric()
	{
	@SuppressWarnings("deprecation")
	String str = RandomStringUtils.randomAlphabetic(5);
	 @SuppressWarnings("deprecation")
	 String num = RandomStringUtils.randomNumeric(10);
	return str+num;
	}
}