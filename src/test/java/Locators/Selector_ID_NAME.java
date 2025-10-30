package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selector_ID_NAME {
    public static void main(String[] args) throws Throwable{
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com/");
        driver.navigate().to("https://adactin.com/HotelApp/index.php");

        driver.manage().window().maximize();
        WebElement elem = driver.findElement(By.id("username"));
        WebElement pass = driver.findElement(By.name("password"));
        WebElement login = driver.findElement(By.id("login"));

        elem.sendKeys("Shubham");
        Thread.sleep(2000);
        pass.sendKeys("Shukla@0000");
        Thread.sleep(2000);

        login.click();

        Thread.sleep(3000);
        driver.quit();

    }
}
