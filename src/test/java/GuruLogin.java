import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.concurrent.TimeUnit;

public class GuruLogin {
    WebDriver driver;

    public GuruLogin() {
    }

    @Test  //code dung de test app
    public void CheckGuru99LoginGivenValidAccountLoginsSuccessfully(){
        WebElement username = driver.findElement(By.name("uid"));
        WebElement pass = driver.findElement(By.name("password"));
        WebElement btnLogin = driver.findElement(By.name("btnLogin"));
        username.sendKeys("mngr636580");
        pass.sendKeys("junaqeb");
        btnLogin.click();

        WebElement title = driver.findElement(By.xpath("//table//tr[@class='heading3']"));
        Assert.assertTrue(title.getText().toLowerCase().contains("manger id : mngr636580"));


    }

    @BeforeTest //chay trc tat ca ham khac
    // dung de khoi tao cac bien, cac cau hinh
    // th nay chay xong thi @test moi dc chay
    public void setUpClass() {
        //chuan bi info cho trinh duyet truoc khi mo va no de test app
        System.setProperty("webdriver.edge.driver", "msedgedriver.exe");
        driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/V4/");

    }

    @AfterTest// th nay chay sau cung
    // sau khi moi @ chay xong thi no moi chay, dung de don dep du lieu, dong ket noi, reset database
    public void tearDownClass() throws InterruptedException {
        Thread.sleep(4000);
        driver.quit();
    }
}
