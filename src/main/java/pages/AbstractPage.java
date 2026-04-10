package pages;

import driver.WebDriverSingleton;
import java.time.Duration;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

@Slf4j
public abstract class AbstractPage {

  private static final int DEFAULT_TIMEOUT_IN_SECONDS = 45;
  private static final int SHORT_TIMEOUT_IN_SECONDS = 15;

  protected final WebDriver driver = WebDriverSingleton.getInstance().getDriver();
  protected final WebDriverWait explicitWait =
      new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT_IN_SECONDS));

  protected final JavascriptExecutor javascriptExecutor =
      (JavascriptExecutor) driver;


  protected boolean isPageLoaded(By locator){
    log.info("Wait for page to be loaded");
    return waitVisibilityOfElementLocated(locator).isDisplayed();
  }

  protected void openPage(String url){
    log.info("Open page {}", url);
    driver.get(url);
  }

  public void switchToLastWindow(){
    String current = driver.getWindowHandle();
    log.debug("Switch to the last window from window:{}", current);
    for (String handle : driver.getWindowHandles()) {
      if (!handle.equals(current)) {
        driver.switchTo().window(handle);
        break;
      }
    }
  }

  protected void click(By locator) {
    waitElementToBeClickable(locator).click();
    log.debug("Click element located {}", locator);
  }

  protected void clickJs(By locator){
    WebElement element = waitVisibilityOfElementLocated(locator);
    log.debug("Click using javascript executor element located {}", locator);
    javascriptExecutor.executeScript("arguments[0].click()", element);
  }

  protected void clickAndWaitElementAttributeToBe(By locator, String attribute, String value){
    click(locator);
    waitElementAttributeTobe(locator, attribute, value);
  }

  protected void type(By locator, String text) {
    WebElement element = waitVisibilityOfElementLocated(locator);
    log.debug("Send text to element located {}", locator);
    element.sendKeys(text);
  }

  protected void sendKeys(By locator, Keys keys) {
    WebElement element = waitVisibilityOfElementLocated(locator);
    log.debug("Send keys {} to element located {}", keys, locator);
    element.sendKeys(keys);
  }

  protected void implicitlyWait(){
    log.debug("Set implicit wait with duration in seconds: {}", SHORT_TIMEOUT_IN_SECONDS);
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(SHORT_TIMEOUT_IN_SECONDS));
  }
  protected WebElement waitVisibilityOfElementLocated(By locator) {
    log.debug("Wait until element located {} will be visible", locator);
    return explicitWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  protected Boolean waitInvisibilityOfElementLocated(By locator) {
    log.debug("Wait until element located {} will be invisible", locator);
    return explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
  }

  protected WebElement waitElementToBeClickable(By locator) {
    log.debug("Wait until element located {} will be clickable", locator);
    return explicitWait.until(ExpectedConditions.elementToBeClickable(locator));
  }

  protected WebElement waitPresenceOfElementLocated(By locator) {
    log.debug("Wait presence of element located {}", locator);
    return explicitWait.until(ExpectedConditions.presenceOfElementLocated(locator));
  }

  protected Boolean waitElementAttributeTobe(By locator, String attribute, String value){
    log.debug("Wait element located {} attribute {} to be {}", locator, attribute, value);
    return explicitWait.until(ExpectedConditions.attributeToBe(locator, attribute, value));
  }


}
