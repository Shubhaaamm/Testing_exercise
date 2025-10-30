import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetVSNavigate {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
//        driver.get("https://www.google.com/");
//        Thread.sleep(2000);
//        String currentUrl = driver.getCurrentUrl();
//        System.out.println("CurrentPageURL" + currentUrl);

        driver.get("https://www.google.com/");

        //To enter the url
        driver.navigate().to("https://www.facebook.com/");
        Thread.sleep(1000);
        //To navigate to previous page
        driver.navigate().back();
        Thread.sleep(1000);
        //To navigate to next page
        driver.navigate().forward();
        Thread.sleep(1000);
        //Refresh current web page
        driver.navigate().refresh();
        driver.quit();
    }
}
