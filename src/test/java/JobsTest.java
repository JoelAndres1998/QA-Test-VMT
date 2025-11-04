import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import page.JobsPage;
import page.LoginPage;


import static org.junit.Assert.assertTrue;

public class JobsTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private JobsPage jobsPage;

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
        jobsPage = new JobsPage(driver);
    }

    @Test
    public void CrearTrabajo() throws InterruptedException {
        //WHEN: Acceder a creacion de Jobs
        jobsPage.clickAddJob();
        assertTrue("No Visible",jobsPage.visualizarTitulo());
        jobsPage.enableJob();
        jobsPage.jobName(ConfigReader.get("jobsTittle"));
        jobsPage.clickImportSetting();
        jobsPage.clickEntity();
        jobsPage.clickBeahovior();
        jobsPage.appendClick();
        jobsPage.clickSource();
        jobsPage.fileclick();
        jobsPage.urlWrite();
        Thread.sleep(2000);
        jobsPage.validateclick();
        Thread.sleep(2000);
        //Then: Guardar
        jobsPage.clickFinish();
    }

    @Test
    public void EditarTrabajo() throws InterruptedException {
        //WHEN: Editar Nombre
        Thread.sleep(2000);
        jobsPage.editeClick();
        Thread.sleep(2000);
        jobsPage.jobName(ConfigReader.get("jobsTittleEdite"));
        Thread.sleep(1000);
        jobsPage.validateclick();
        Thread.sleep(2000);
        //Then: Guardar Edicion.
        jobsPage.clickFinish();
    }
    @Test
    public void EliminarTrabajo() throws InterruptedException {
        //When: Acceder a edicion
        Thread.sleep(2000);
        jobsPage.editeClick();
        Thread.sleep(3000);
        //Then: Eliminar Job
        jobsPage.deleteClick();
        jobsPage.okBtn();
    }
    @After
    public void Close(){
        if (driver != null){
            driver.quit();
        }
    }
}
