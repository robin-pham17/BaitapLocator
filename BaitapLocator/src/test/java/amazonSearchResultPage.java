import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class amazonSearchResultPage {
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver chromeDriver = new ChromeDriver(options);
        chromeDriver.manage().window().maximize();
        chromeDriver.get("https://www.amazon.com/");

// Locator 1 - Ảnh sản phẩm
        WebElement loc1 = chromeDriver.findElement(By.xpath("//*[@id=\"8720a54d-ff1f-44cd-9019-3667317a44b4\"]/div/div/span/div/div/div[1]/span/a/div/img"));

// Locator 2 - Giá hoặc thông tin khác
        WebElement loc2 = chromeDriver.findElement(By.xpath("//*[@id=\"8720a54d-ff1f-44cd-9019-3667317a44b4\"]/div/div/span/div/div/div[2]/div[3]/div/div[1]/a/div/span[2]"));

// Locator 3 - Một span khác
        WebElement loc3 = chromeDriver.findElement(By.xpath("//*[@id=\"8720a54d-ff1f-44cd-9019-3667317a44b4\"]/div/div/span/div/div/div[2]/div[3]/div/div[1]/a/span[1]/span[2]"));

// Locator 4 - Ô tìm kiếm (XPath ổn định hơn)
        WebElement loc4 = chromeDriver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]"));

// Locator 5 - Giỏ hàng (XPath ổn định)
        WebElement loc5 = chromeDriver.findElement(By.xpath("//*[@id=\"nav-cart\"]"));

// Locator 7 - Nút button (có thể là "Add to cart" hoặc tương tự)
        WebElement locator7 = chromeDriver.findElement(By.xpath("//*[@id=\"a-autoid-91-announce\"]"));

// Locator 8 - Tiêu đề sản phẩm (ID động thứ hai)
        WebElement locator8 = chromeDriver.findElement(By.xpath("//*[@id=\"c86bef4e-792a-4574-8e8f-1d83fb687d49\"]/div/div/span/div/div/div[3]/div[1]/a/h2"));

// Locator 9 - Div chứa rating hoặc thông số
        WebElement locator9 = chromeDriver.findElement(By.xpath("//*[@id=\"c86bef4e-792a-4574-8e8f-1d83fb687d49\"]/div/div/span/div/div/div[3]/div[4]/div[1]/div/div[2]/div"));

// Locator 10 - Tiêu đề dạng khác
        WebElement locator10 = chromeDriver.findElement(By.xpath("//*[@id=\"c86bef4e-792a-4574-8e8f-1d83fb687d49\"]/div/div/span/div/div/div[3]/div[1]/div/h2"));

// Locator 12 - Checkbox hoặc label (không chắc chắn)
        WebElement locator12 = chromeDriver.findElement(By.xpath("//*[@id=\"p_n_g-101015233022111/121075132011\"]/span/a/div/label/i"));

// Locator 13 - Kết quả tìm kiếm (heading)
        WebElement locator13 = chromeDriver.findElement(By.xpath("//*[@id=\"search\"]/span/div/h1/div/div[1]/div/h2/span[1]"));
    }
}
