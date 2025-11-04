package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CustomerPage {
    private WebDriver driver;

    private By customerSide = By.id("menu-magento-customer-customer");
    private By customerIn = By.cssSelector("[data-ui-id='menu-magento-customer-customer-manage']");
    private By addCustomer = By.cssSelector("[title='Add New Customer' ]");
    private By nameInput = By.cssSelector("[name='customer[firstname]']");
    private By lastNameInput = By.cssSelector("[name='customer[lastname]']");
    private By emailInput = By.cssSelector("[name='customer[email]']");
    private By saveBtn = By.cssSelector("[title='Save Customer']");
    private By filterInput = By.id("fulltext");
    private By customerCell = By.cssSelector("tr:nth-of-type(2) > td:nth-of-type(3) > div");



    public CustomerPage(WebDriver driver){
        this.driver = driver;
    }

    public void clickCustomer(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(customerSide));
        element.click();
    }

    public void clickCustomerIn(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(customerIn));
        element.click();
    }

    public void createCustomerIn(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(addCustomer));
        element.click();
    }

    public void insertName(String name){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(nameInput)
        );
        element.clear();
        element.sendKeys(name);
    }

    public void insertLastName(String name){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(lastNameInput)
        );
        element.clear();
        element.sendKeys(name);
    }

    public void inserEmail(String name){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(emailInput)
        );
        element.clear();
        element.sendKeys(name);
    }

    public void clicSaveBtn(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
        element.click();
    }

    public void insertFilter(String name){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(filterInput)
        );
        element.clear();
        element.sendKeys(name);
    }

    public boolean validarTextoCustomer(String name) {
        try {
            // Esperar a que el elemento exista y obtener su texto
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement cell = wait.until(ExpectedConditions.visibilityOfElementLocated(customerCell));
            String textoReal = cell.getText().trim();

            // Comparar con el valor esperado
            return textoReal.equals(name);
        } catch (Exception e) {
            return false;
        }
    }

}
