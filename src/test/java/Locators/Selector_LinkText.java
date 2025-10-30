package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selector_LinkText {
    public static void main(String[] args) throws Throwable {
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com/");

        driver.navigate().to("https://testpages.herokuapp.com/styled/basic-html-form-test.html");
        Thread.sleep(2000);

//        WebElement username = driver.findElement(By.name("name"));
//        WebElement password = driver.findElement(By.name("password"));

        WebElement linktext = driver.findElement(By.linkText("About"));

        linktext.click();
        Thread.sleep(3000);
        driver.navigate().back();
        Thread.sleep(2000);
        driver.quit();

    }
}
