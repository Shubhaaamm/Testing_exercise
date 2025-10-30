package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Selector_Xpath {
    public static void main(String[] args) throws Throwable{

        WebDriver driver = new ChromeDriver();


        driver.get("https://www.linkedin.com/checkpoint/rm/sign-in-another-account?fromSignIn=true");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys(
                "cktdshubham@gmail.com");
        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(
                "Shukla@2020");
        driver.findElement(By.xpath("//*[@id=\"organic-div\"]/form/div[4]/button")).click();
        Thread.sleep(10000);
        driver.quit();

    }
}
