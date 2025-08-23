package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.DriverManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FlipkartSearchPage {



    public FlipkartSearchPage()
    {
        System.out.print(DriverManager.getDriver());
        PageFactory.initElements(DriverManager.getDriver(),this);

    }

    @FindBy(xpath ="//input[@class='Pke_EE']")
     WebElement a;

    @FindBy(xpath ="//div[@class='cPHDOP col-12-12']/div[contains(@class,'_75nlfW')]")
    List<WebElement> products;




    public  void enterValue(String value)
    {
        a.sendKeys(value);
        a.sendKeys(Keys.ENTER);
    }
    public  void getNumberOfProduct() throws InterruptedException {
        int sizeP=0;
        List<List> combinedList= new ArrayList<>();
        //combinedList.add(products);
        try {
            while (DriverManager.getDriver().findElement(By.xpath("//span[contains(text(),'Next')]")).isDisplayed()) {
                Thread.sleep(2000);
                sizeP = sizeP + DriverManager.getDriver().findElements(By.xpath("//div[@class='cPHDOP col-12-12']/div[contains(@class,'_75nlfW')]")).size();
                List<WebElement> eachPage= DriverManager.getDriver().findElements(By.xpath("//div[@class='cPHDOP col-12-12']/div[contains(@class,'_75nlfW')]"));
                  combinedList.add(eachPage);
                  for(WebElement w:eachPage)
                  {
                      w.click();
                      String parentWindow=DriverManager.getDriver().getWindowHandle();
                      Set<String> allWindows=DriverManager.getDriver().getWindowHandles();
                      for(String win:allWindows)
                      {
                          if(!parentWindow.equals(win))
                          {
                              DriverManager.getDriver().switchTo().window(win);
                              System.out.println(DriverManager.getDriver().getTitle());
                              DriverManager.getDriver().close();
                          }

                      }
                      DriverManager.getDriver().switchTo().window(parentWindow);

                  }
                Thread.sleep(20);

                DriverManager.getDriver().findElement(By.xpath("//span[contains(text(),'Next')]")).click();
            }
        }catch (Exception e) {
               System.out.println(sizeP);
           }
        System.out.println(sizeP);
        System.out.println(combinedList.size());

        List<WebElement> allElement= (List<WebElement>) combinedList.stream().flatMap(i->i.stream()).collect(Collectors.toList());

    }

    }

