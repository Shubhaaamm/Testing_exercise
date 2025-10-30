package Drag_and_Drop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_and_Drop {
    public static void main(String[] args) throws Throwable{
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();


        driver.get("https://www.globalsqa.com/demo-site/draganddrop/");

        WebElement frame = driver.findElement(By.xpath("//iframe[contains(@class, 'demo-frame')]"));
        driver.switchTo().frame(frame);

        WebElement source = driver.findElement(By.xpath("//*[@id='gallery']/li[1]")); // First image
        WebElement target = driver.findElement(By.id("trash")); // Trash area

        Actions actions = new Actions(driver);
        actions.dragAndDrop(source, target).build().perform();

        Thread.sleep(2000);
        int itemsInTrash = driver.findElements(By.xpath("//*[@id='trash']/ul/li")).size();
        if (itemsInTrash > 0) {
            System.out.println(" Drag and dropped");
        } else {
            System.out.println(" failed!");
        }
        Thread.sleep(2000);
        driver.quit();
    }
}
