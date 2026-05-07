import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class airbnbHomePage {
    public static void  main(String[] args ) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver chromeDriver = new ChromeDriver(options);
        chromeDriver.manage().window().maximize();
        chromeDriver.get("https://demo5.cybersoft.edu.vn/");

        WebElement  locator1 = chromeDriver.findElement(By.xpath("//span[contains(text(), 'CyberSoft')]"));
        locator1.click();

        // Locator 2
        WebElement locator2 = chromeDriver.findElement(By.xpath("//a[contains(@class,'text-[#FE6B6E] smm:px-3 smm:py-2 smm:block')]"));
        locator2.click();

// Locator 3
        WebElement locator3 = chromeDriver.findElement(By.xpath("//a[normalize-space()='About']"));
        locator3.click();

// Locator 4
        WebElement locator4 = chromeDriver.findElement(By.xpath("//img[contains(@class,'h-10')]"));
        locator4.click();

// Locator 5
        WebElement locator5 = chromeDriver.findElement(By.xpath("//div[@id='root']/div[contains(@class,'container')]//div[contains(@class,'grid')]/div[1]"));
        locator5.click();

// Locator 6
        WebElement locator6 = chromeDriver.findElement(By.xpath("//div[@id='root']/div[contains(@class,'container')]//div[contains(@class,'grid')]/div[3]"));
        locator6.click();

// Locator 7
        WebElement locator7 = chromeDriver.findElement(By.xpath("//div[@id='root']/div[contains(@class,'container')]//div[contains(@class,'grid')]/div[5]"));
        locator7.click();

// Locator 8 (nút cộng '+')
        WebElement locator8 = chromeDriver.findElement(By.xpath("//div[normalize-space()='+']"));
        locator8.click();

// Locator 9 (nút trừ '-')
        WebElement locator9 = chromeDriver.findElement(By.xpath("//div[normalize-space()='-']"));
        locator9.click();

// Locator 10
        WebElement locator10 = chromeDriver.findElement(By.xpath("//h2[contains(text(),'Hồ Chí Minh')]"));
        locator10.click();

// Locator 11
        WebElement locator11 = chromeDriver.findElement(By.xpath("//h2[contains(text(),'Cần Thơ')]"));
        locator11.click();

// Locator 12
        WebElement locator12 = chromeDriver.findElement(By.xpath("//button[contains(text(),'Loại nơi ở')]"));
        locator12.click();

// Locator 13
        WebElement locator13 = chromeDriver.findElement(By.xpath("//button[contains(text(),'Giá')]"));
        locator13.click();

// Locator 14 (XPath dài - đã giữ nguyên theo yêu cầu)
        WebElement locator14 = chromeDriver.findElement(By.xpath("//a[contains(@href,'/rooms/nha-trang')]//p[contains(@class,'text-gray-700')]"));
        String loc14 = locator14.getText();
        System.out.println(loc14);


        Thread.sleep(2000);
        chromeDriver.quit();
    }
}
