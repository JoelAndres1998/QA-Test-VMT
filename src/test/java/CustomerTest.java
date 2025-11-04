import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import page.CustomerPage;
import page.LoginPage;
import static org.junit.Assert.assertTrue;

public class CustomerTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private CustomerPage customerPage;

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
        customerPage = new CustomerPage(driver);
    }

    @Test
    public void CrearCustome() throws InterruptedException {
        //WHEN: Acceder a customer
        customerPage.clickCustomer();
        Thread.sleep(1000);
        customerPage.clickCustomerIn();
        customerPage.createCustomerIn();
        Thread.sleep(2000);
        customerPage.insertName(ConfigReader.get("fristName"));
        customerPage.insertLastName(ConfigReader.get("LastName"));
        customerPage.inserEmail(ConfigReader.get("email"));
        //Then: Guardar
        customerPage.clicSaveBtn();
    }

    @Test
    public void validarCustome() throws InterruptedException {
        //WHEN: Acceder a customer
        customerPage.clickCustomer();
        Thread.sleep(1000);
        customerPage.clickCustomerIn();
        customerPage.insertFilter(ConfigReader.get("jobsTittle"));
        //Then: Guardar
        assertTrue("No coincide",customerPage.validarTextoCustomer(ConfigReader.get("jobsTittle")));
    }

    @After
    public void Close(){
        if (driver != null){
            driver.quit();
        }
    }
}
