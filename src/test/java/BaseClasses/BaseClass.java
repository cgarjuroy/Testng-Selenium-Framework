package BaseClasses;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	public WebDriver driver;
	public Properties p;
	@BeforeClass
	@Parameters("browser")
	public void setup(String browser) throws FileNotFoundException, IOException {
		p=new Properties();	
		p.load(new FileInputStream(".//src//test//resource//Config.properties"));
		
		//Remote
		if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities capability = new DesiredCapabilities();
			capability.setPlatform(Platform.WIN11);
			switch(browser.toLowerCase()) {
			case "chrome" : capability.setBrowserName("chrome"); break;
			case "edge" : capability.setBrowserName("edge"); break;
			case "firefox" : capability.setBrowserName("firefox"); break;
			default : System.out.println("Incorrect browser"); return;
			}
			driver = new RemoteWebDriver(new URL("http://169.254.151.182:4444/wd/hub"),capability);
		}
		
		//local
		if (p.getProperty("execution_env").equalsIgnoreCase("local")) {
		switch(browser.toLowerCase()) {
		case "chrome" : driver = new ChromeDriver(); break;
		case "edge" : driver = new EdgeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		default : System.out.println("Incorrect browser"); return;
		}
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.get(p.getProperty("appUrl"));
		driver.manage().window().maximize();
	}
	
	@AfterClass
	public void teardown() {
		driver.quit();
	}
	
	  public String randomAlpha() {
		  String alpha = RandomStringUtils.insecure().nextAlphabetic(5);
		  return alpha;
	  }
	  
	  public String randomAlphaNumeric() {
		  String alphaNumeric = RandomStringUtils.insecure().nextAlphanumeric(5);
		  return alphaNumeric;
	  }
	  
	  public String randomNumeric() {
		  String numeric = RandomStringUtils.insecure().nextNumeric(5);
		  return numeric;
	  }
		
}
