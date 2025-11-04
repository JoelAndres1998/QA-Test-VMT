import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import page.LoginPage;

import static org.junit.Assert.assertTrue;

public class LoginTest {
    private WebDriver driver;
    private LoginPage loginPage;

    @Before
    public void DriverConnect(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        //GIVEN: Se abre pagina de login
        driver.get(ConfigReader.get("Url"));
        loginPage = new LoginPage(driver);
    }

    @Test
    public void LoginExitoso(){
        //WHEN: Se ingresan las Credenciales.
        loginPage.ingresarUsuario(ConfigReader.get("user"));
        loginPage.ingresarPassword(ConfigReader.get("password"));
        loginPage.clickLogin();
        //THEN: Visualizar SideBase
        assertTrue("login Fallido",loginPage.loginExitoso());
    }

    @Test
    public void CintarOpciones(){
        //WHEN: Se ingresan las credenciales.
        loginPage.ingresarUsuario(ConfigReader.get("user"));
        loginPage.ingresarPassword(ConfigReader.get("password"));
        loginPage.clickLogin();
        //THEN: Visualizar cinta de opciones disponibles para el usuario.
        assertTrue("No visible",loginPage.visualizarDashBoard());
        assertTrue("No visible",loginPage.visualizarSales());
        assertTrue("No visible",loginPage.visualizarCatalog());
        assertTrue("No visible",loginPage.visualizarCustomers());
        assertTrue("No visible",loginPage.visualizarContent());
        assertTrue("No visible",loginPage.visualizarStore());
        assertTrue("No visible",loginPage.visualizarSystem());
    }

    @After
    public void Close(){
        if (driver != null){
            driver.quit();
        }
    }
}
