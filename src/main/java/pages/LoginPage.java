package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class LoginPage extends AbstractPage{


  private static final By EMAIL_INPUT_LOCATOR = By.name("username");
  private static final By NEXT_BUTTON_LOCATOR =
      By.cssSelector("button[type='submit']");
  private static final By PASSWORD_INPUT_LOCATOR = By.name("password");

  public LoginPage typeEmail(String email){
    click(EMAIL_INPUT_LOCATOR);
    type(EMAIL_INPUT_LOCATOR, email);
    sendKeys(EMAIL_INPUT_LOCATOR, Keys.ENTER);
    return this;
  }

  public LoginPage typePassword(String password){
    click(PASSWORD_INPUT_LOCATOR);
    type(PASSWORD_INPUT_LOCATOR, password);
    return this;
  }

  public LoginPage clickNextButton(){
    click(NEXT_BUTTON_LOCATOR);
    return this;
  }

}
