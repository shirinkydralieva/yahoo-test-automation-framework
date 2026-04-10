package pages;

import org.openqa.selenium.By;

public class MailFolderPage extends AbstractPage {

  private static final String MAIL_IN_FOLDER_LOCATOR_PATTERN
      = "div[data-test-id='message-list-item'] div[title='%s']";

  public MailDialogPage clickMailInFolderBySubject(String subject){
    click((By.cssSelector(String.format(MAIL_IN_FOLDER_LOCATOR_PATTERN, subject))));
    return new MailDialogPage();
  }

  public boolean isMailDisplayed(String subject){
    return waitVisibilityOfElementLocated(
        By.cssSelector(String.format(MAIL_IN_FOLDER_LOCATOR_PATTERN, subject))
    ).isDisplayed();
  }

  public boolean isMailDisappeared(String subject){
    return waitInvisibilityOfElementLocated(
        By.cssSelector(String.format(MAIL_IN_FOLDER_LOCATOR_PATTERN, subject))
    );
  }

}
