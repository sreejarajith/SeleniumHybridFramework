package com.Sreeja.SaucedemoPages;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeMethod;

public class BrowserInitialization {
public WebDriver driver;
public Properties props;
public Logger logger;
@BeforeMethod
public void browserSetUp() throws IOException {
	logger=LogManager.getLogger();
	logger.info("Reading files");
	props=new Properties();
	FileReader fr= new FileReader("./testdata/config.properties");
	props.load(fr);
	String browsername =props.getProperty("browser");
	switch(browsername.toLowerCase()) {
	case"chrome": driver=new ChromeDriver();break;
	case"edge": driver=new EdgeDriver();break;
	default:
		driver=new ChromeDriver();break;
	}
	
	driver.get(props.getProperty("url"));
	logger.info("get URL");
}

}
