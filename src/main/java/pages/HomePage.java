package pages;

import org.openqa.selenium.By;

public class HomePage extends AbstractPage {

  private static final By SIGN_IN_BUTTON =
      By.xpath("//*[contains(@class,'signin') or contains(@aria-label,'Sign')]");

  public LoginPage clickSignInButton(){
    click(SIGN_IN_BUTTON);
    return new LoginPage();
  }

}
