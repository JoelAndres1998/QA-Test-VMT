package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    private By userInput = By.id("username");
    private By passInput = By.id("login");
    private By loginBtn = By.cssSelector("[class='action-login action-primary']");
    private By sideTittle = By.cssSelector("[title='Magento Admin Panel']");
    private By bashBoardSide = By.id("menu-magento-backend-dashboard");
    private By saleSide = By.id("menu-magento-sales-sales");
    private By catalogSide = By.id("menu-magento-catalog-catalog");
    private By customersSide = By.id("menu-magento-customer-customer");
    private By contentSide = By.id("menu-magento-backend-content");
    private By storeSide = By.id("menu-magento-backend-stores");
    private By systemSide = By.id("menu-magento-backend-system");


    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void ingresarUsuario (String usuario){
        driver.findElement(userInput).sendKeys(usuario);
    }

    public void ingresarPassword(String password){
        driver.findElement(passInput).sendKeys(password);
    }

    public void clickLogin(){
        driver.findElement(loginBtn).click();
    }

    public boolean loginExitoso(){
        try {
            return driver.findElement(sideTittle).isDisplayed();
        }catch (Exception e){
            return  false;
        }
    }

    public boolean visualizarDashBoard(){
        try {
            return  driver.findElement(bashBoardSide).isDisplayed();
        }catch (Exception e){
            return  false;
        }
    }
    public boolean visualizarSales(){
        try {
            return driver.findElement(saleSide).isDisplayed();
        }catch (Exception e){
            return  false;
        }
    }
    public boolean visualizarCatalog(){
        try {
            return driver.findElement(catalogSide).isDisplayed();
        }catch (Exception e){
            return false;
        }
    }
    public boolean visualizarCustomers(){
        try {
            return driver.findElement(customersSide).isDisplayed();
        }catch (Exception e){
            return false;
        }
    }
    public boolean visualizarContent(){
        try {
            return driver.findElement(contentSide).isDisplayed();
        }catch (Exception e){
            return false;
        }
    }

    public boolean visualizarStore(){
        try {
            return driver.findElement(storeSide).isDisplayed();
        }catch (Exception e){
            return false;
        }
    }

    public boolean visualizarSystem(){
        try {
            return driver.findElement(systemSide).isDisplayed();
        }catch (Exception e){
            return false;
        }
    }
}
