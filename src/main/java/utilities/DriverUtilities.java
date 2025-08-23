package utilities;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Before;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverUtilities {



    public static void initiateDriver()
    {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        //options.addArguments("--remote-allow-origins=*");
        WebDriver driver=new ChromeDriver();
        DriverManager.setDriver(driver);
    }
    public static void initiateRemoteDriver() throws MalformedURLException {
        DesiredCapabilities ds= new DesiredCapabilities();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-dev-shm-usage");

        ds.setCapability(ChromeOptions.CAPABILITY, options);
        ds.setBrowserName("chrome");
        URL seleniumGridUrl = new URL("http://localhost:4444"); // Replace with your grid's URL

        WebDriver rm=new RemoteWebDriver(seleniumGridUrl, ds);
        DriverManager.setDriver(rm);
    }
    public static void openBrowser(String url)
    {


        DriverManager.getDriver().get(url);
        DriverManager.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
        DriverManager.getDriver().manage().window().maximize();
        System.out.print(DriverManager.getDriver().getTitle());
    }


    }

