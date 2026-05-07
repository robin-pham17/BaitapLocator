import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;


public class hrmAdminPage {
    public static void  main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver chromeDriver = new ChromeDriver(options);
        chromeDriver.manage().window().maximize();
        chromeDriver.get("https://opensource-demo.orangehrmlive.com/");

       // WebDriverWait wait = new WebDriverWait(chromeDriver, Duration.ofSeconds(30));
        Thread.sleep(3000);
        // Step 1: dang nhap

        //Dien username

        By byTxtUsername = By.name("username");
        WebElement txtUsername = chromeDriver.findElement(byTxtUsername);
        txtUsername.sendKeys("Admin");

        //Dien password

        By byTxtPassword = By.name("password");
        WebElement txtPassword = chromeDriver.findElement(byTxtPassword);
        txtPassword.sendKeys("admin123");

        //Click Login
        // By byBtnLogin = By.xpath("//button[@type='submit']");
        WebElement btnLogin = chromeDriver.findElement(By.xpath("//button[@type='submit']"));
        btnLogin.click();

        //Locator 2
//        Thread.sleep(3000);
//        WebElement btnPIM = chromeDriver.findElement(By.xpath("//a[contains(@href, 'pim')]"));
//        btnPIM.click();
//        //Locator 3
//        Thread.sleep(2000);
//        WebElement btnLeave = chromeDriver.findElement(By.xpath("//a[contains(@href, 'leave')]"));
//        btnLeave.click();

        // chon Admin - Locator 1
        Thread.sleep(2000);
        // By byBtnAdmin = By.xpath("//a[contains(@href, 'admin')]");
        WebElement btnAdmin = chromeDriver.findElement(By.xpath("//a[contains(@href, 'admin')]"));
        btnAdmin.click();

        //Locator 4
        Thread.sleep(2000);
        WebElement txtSrchUsername = chromeDriver.findElement(By.xpath("//div[contains(@class, 'oxd-input-group')]//input[contains(@class, 'oxd-input')]"));
        txtSrchUsername.sendKeys("admin");


        //Locator 5,6,7
        Thread.sleep(2000);
        WebDriverWait wait = new WebDriverWait(chromeDriver, Duration.ofSeconds(30));
        WebElement dropdownUserRole = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[contains(., 'User Role')]//following::div[1]//div[@class='oxd-select-text-input']")));

        dropdownUserRole.click();

        WebElement adminOption = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@role='listbox']//span[text()='Admin']")
        ));
        adminOption.click();
        Thread.sleep(2000);
        dropdownUserRole.click();

        WebElement ESSOption = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@role='listbox']//span[text()='ESS']")
        ));
        ESSOption.click();

        //Locator 8,9

        WebElement EmpName = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Type for hints...']")
        )); EmpName.sendKeys("manda user");

        WebElement BtnReset = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[normalize-space()='Reset']")));
        BtnReset.click();

        WebElement BtnSearch = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[normalize-space()='Search']")));
        BtnSearch.click();
        //Locator 11
        WebElement UserMng = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[normalize-space()='User Management']")));
        UserMng.click();

        WebElement locator12 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@role='table']//div[@role='row']//div[@role='cell'][2])[2]")));
        locator12.click();

        WebElement locator13 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@role='table']//div[@role='row']//div[@role='cell'][3])[2]")));
        locator13.click();

        WebElement locator14 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@role='row']//i[contains(@class, 'bi-trash')])[2]")));
        locator14.click();

        WebElement locator15 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@role='row']//i[contains(@class, 'bi-pencil')])[2]")));
        locator15.click();

        WebElement locator16 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@role='table']//div[@role='columnheader'])[3]")));
        locator16.click();

        WebElement locator17 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@role='table']//div[@role='columnheader'])[4]")));
        locator17.click();

        WebElement locator18 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//header/div[1]/div[1]/span")));
        locator18.click();

        WebElement locator19 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='oxd-sidepanel-body']//button")));
        locator19.click();

        WebElement locator20 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='oxd-table-filter-header-options']/div[3]/button")));
        locator20.click();

        Thread.sleep(3000);
        chromeDriver.quit();
    }
}
