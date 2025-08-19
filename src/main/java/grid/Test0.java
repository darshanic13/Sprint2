package grid;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Test0 {
      public WebDriver driver;
      
      @Test
      public void demo() throws MalformedURLException {
    	  DesiredCapabilities cap = new DesiredCapabilities();
    	  cap.setBrowserName("chrome");
    	  
    	  String hubURL = " http://192.168.146.136:4444";
    	  
    	  driver = new RemoteWebDriver(new URL(hubURL),cap);
    	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	  driver.get("https://www.amazon.in/");
    	  driver.findElement(By.id("twotabsearchtextbox")).sendKeys("phone");
      }
}
