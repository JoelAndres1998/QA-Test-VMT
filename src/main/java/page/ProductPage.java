package page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {
    private WebDriver driver;

    private By productSide = By.id("menu-magento-catalog-catalog");
    private By productIn = By.cssSelector("[data-ui-id='menu-magento-catalog-catalog-products']");
    private By createBtn = By.cssSelector("[data-ui-id='products-list-add-new-product-button']");
    private By inputName = By.cssSelector("[name='product[name]']");
    private By inputSku = By.cssSelector("[name='product[sku]']");
    private By inputPrice = By.cssSelector("[name='product[price]']");
    private By saveBtn = By.id("save-button");
    private By imagenSide = By.cssSelector("[data-index='gallery' ]");
    private By inputImag = By.cssSelector("[class='uppy-Dashboard-input']");

    public ProductPage(WebDriver driver){
        this.driver = driver;
    }

    public void clickProducts(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(productSide));
        element.click();
    }
    public void clickProductsIn(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(productIn));
        element.click();
    }

    public void createProductBtn(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(createBtn));
        element.click();
    }

    public void setInputProduct(String name){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(inputName)
        );
        element.clear();
        element.sendKeys(name);
    }

    public void setInputSku(String name){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(inputSku)
        );
        element.clear();
        element.sendKeys(name);
    }

    public void setInputPrice(String name){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(inputPrice)
        );
        element.clear();
        element.sendKeys(name);
    }
    public void setImagenSide(){
        WebElement element = driver.findElement(imagenSide);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);
        element.click();
    }

    public void setInputImag(){
        // Ruta absoluta del archivo
        String rutaArchivo = System.getProperty("user.dir") + "/src/main/resources/testing-qa-educacionit.jpg";

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Esperar a que al menos un input esté presente en el DOM
        WebElement input = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(inputImag)).get(0);

        // Enviar la ruta del archivo al primer input
        input.sendKeys(rutaArchivo);
    }

    public void clickSaveBtn(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
        element.click();
    }
}
