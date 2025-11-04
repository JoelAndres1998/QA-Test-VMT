import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.experimental.theories.Theories;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import page.LoginPage;
import page.ProductPage;

public class ProductTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private ProductPage productPage;

    @Before
    public void DriverConnect(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("Url"));
        loginPage = new LoginPage(driver);

        //GIVEN: Se inicia Sesion
        loginPage.ingresarUsuario(ConfigReader.get("user"));
        loginPage.ingresarPassword(ConfigReader.get("password"));
        loginPage.clickLogin();
        productPage = new ProductPage(driver);
    }

    @Test
    public void crearProduct() throws InterruptedException {
        //WHEN: Acceder a products
        productPage.clickProducts();
        Thread.sleep(1000);
        productPage.clickProductsIn();
        Thread.sleep(1000);
        productPage.createProductBtn();
        Thread.sleep(2000);
        productPage.setInputProduct(ConfigReader.get("productName"));
        productPage.setInputSku(ConfigReader.get("sku"));
        productPage.setInputPrice(ConfigReader.get("price"));
        productPage.setImagenSide();
        Thread.sleep(1000);
        productPage.setInputImag();
        productPage.clickSaveBtn();
    }

    @After
    public void Close(){
        if (driver != null){
            driver.quit();
        }
    }
}