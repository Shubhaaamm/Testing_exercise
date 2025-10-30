package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selector_CSSSelector {
    public static void main(String[] args) throws Throwable{
        WebDriver driver = new ChromeDriver();
        driver.get("https://testpages.herokuapp.com/styled/basic-html-form-test.html");
        Thread.sleep(2000);

        WebElement ele = driver.findElement(By.cssSelector("input[name = 'username']"));
        ele.sendKeys("Shubham");

        WebElement submt = driver.findElement(By.cssSelector("input[name = 'submitbutton']"));
        submt.click();
//        Thread.sleep(2000);
        driver.quit();
    }
}
