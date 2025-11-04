package page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;


import java.time.Duration;

public class JobsPage {
    private WebDriver driver;

    private By btnAddJobs = By.cssSelector("[title='Add New Job']");
    private By newJobTittle = By.cssSelector("[class='page-title']");
    private By enableJobSwitch = By.cssSelector("[name='is_active']");
    private By jobTitle = By.cssSelector("input[name='title']");
    private By importSetting = By.cssSelector("[data-index='settings']");
    private By entity = By.cssSelector("[name='entity']");
    private By behaviorSettings = By.cssSelector("[data-index='behavior']");
    private By behavior = By.cssSelector("[name='behavior']");
    private By sourceSetting = By.cssSelector("[data-index='source']");
    private By importSource = By.cssSelector("[name='import_source']");
    private By urlInput = By.cssSelector("[name='google_file_path']");
    private By valiateBtn = By.cssSelector("[data-index='check_button']");
    private By finishBtn = By.cssSelector("[title='Save Job']");
    private By btnEdite = By.cssSelector("tr:nth-of-type(2)>td:nth-of-type(9)>a[class='action-menu-item']");
    private By deleteJob = By.cssSelector("[id='delete']");
    private By okBtn = By.cssSelector("[class='action-primary action-accept']");


    public JobsPage(WebDriver driver){
        this.driver = driver;
    }

    public void clickAddJob(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement agregarJob = wait.until(ExpectedConditions.elementToBeClickable(btnAddJobs));
        agregarJob.click();
    }

    public void enableJob() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(enableJobSwitch));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
    }

    public void jobName(String nameJob) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement inputJobTitle = wait.until(
                ExpectedConditions.elementToBeClickable(jobTitle)
        );
        inputJobTitle.clear();
        inputJobTitle.sendKeys(nameJob);
    }

    public void clickImportSetting() {
        WebElement element = driver.findElement(importSetting);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);
        element.click();
    }

    public void clickEntity(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement combo = wait.until(ExpectedConditions.visibilityOfElementLocated(entity));
        Select select = new Select(combo);
        select.selectByValue("catalog_product");
    }

    public void clickBeahovior(){
        WebElement element = driver.findElement(behaviorSettings);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);
        element.click();
    }

    public void appendClick(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement combo = wait.until(ExpectedConditions.visibilityOfElementLocated(behavior));
        Select select = new Select(combo);
        select.selectByValue("append");
    }

    public void clickSource(){
        WebElement element = driver.findElement(sourceSetting);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);
        element.click();
    }

    public void fileclick(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement combo = wait.until(ExpectedConditions.visibilityOfElementLocated(importSource));
        Select select = new Select(combo);
        select.selectByValue("google");
    }
    public void urlWrite(){
        String url = "http://docs.google.com/feeds/download/spreadsheets/Export?key=13FemIzzexF5koAdQYjbcKscqoCfXyknYWkQkbSZGPsk&exportFormat=csv&gid=23484138";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(urlInput));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1];" +
                        "arguments[0].dispatchEvent(new Event('input'));" +
                        "arguments[0].dispatchEvent(new Event('change'));",
                input,
                url
        );
    }
    public void validateclick(){
        WebElement element = driver.findElement(valiateBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);
        element.click();
    }

    public void clickFinish(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement agregarJob = wait.until(ExpectedConditions.elementToBeClickable(finishBtn));
        agregarJob.click();
    }

    public void editeClick(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(btnEdite));
        element.click();
    }

    public void deleteClick(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        By spinner = By.cssSelector("[data-role='spinner']");
        wait.until(ExpectedConditions.invisibilityOfElementLocated(spinner));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(deleteJob));
        element.click();
    }

    public void okBtn(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(okBtn));
        element.click();
    }

    public boolean visualizarTitulo(){
        try {
            return  driver.findElement(newJobTittle).isDisplayed();
        }catch (Exception e){
            return false;
        }
    }

}
