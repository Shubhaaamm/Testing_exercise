package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selector_ClassName {
    public static void main(String[] args) throws Throwable{
        WebDriver driver = new ChromeDriver();
        driver.get("https://testpages.herokuapp.com/styled/basic-html-form-test.html");
        WebElement elem = driver.findElement(By.className("explanation"));
        WebElement para = elem.findElement(By.tagName("p"));

        System.out.println(para.getText());

        Thread.sleep(3000);

        driver.quit();
    }
}
