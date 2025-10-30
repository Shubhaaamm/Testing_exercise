package SwitchTab;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class SwitchTab {
    public static void main(String[] args) throws Throwable {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.linkedin.com/checkpoint/rm/sign-in-another-account?fromSignIn=true");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys(
                "cktdshubham@gmail.com");
        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(
                "Shukla@2020");
        driver.findElement(By.xpath("//*[@id=\"organic-div\"]/form/div[4]/button")).click();
        Thread.sleep(3000);

        driver.findElement(By.linkText("About")).click();
        String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
        System.out.println("Title of new tab: " + driver.getTitle());
        Thread.sleep(2000);
        driver.close();
        driver.switchTo().window(parentWindow);

        System.out.println("Back to main tab: " + driver.getTitle());

        driver.quit();

    }
}
