package pages;

import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

@Slf4j
public class MailDialogPage extends AbstractPage{

  private static final By COMPOSE_BUTTON_LOCATOR =
      By.cssSelector("button[data-test-id='left-rail-Compose-icon']");
  private static final By RECIPIENT_INPUT_LOCATOR =
      By.cssSelector("input[aria-label='To']");
  private static final By SUBJECT_INPUT_LOCATOR = By.cssSelector(
      "input[id='compose-subject-input'][aria-label='Subject']");
  private static final By MAIL_BODY_INPUT = By.xpath(
      "//div[contains(@aria-label, 'Message body')]");
  private static final By CLOSE_MAIL_BUTTON_LOCATOR = By.xpath(
      "//button[contains(@aria-label, 'Save & close')]");
  private static final By SEND_MAIL_BUTTON_LOCATOR = By.xpath(
      "//button[@data-test-id='compose-send-button']");

  private static final String MAIL_SUBJECT_TEXT_PATTERN
      = "//div[@data-test-id='collapsed-recipient-container']/span[contains(@title, '%s')]";
  private static final By MAIL_DIALOG =
      By.cssSelector("div[data-test-id='compose-styler']");


  public MailDialogPage clickComposeButton() {
    click(COMPOSE_BUTTON_LOCATOR);
    return this;
  }

  public MailDialogPage typeRecipient(String recipient) {
    click(RECIPIENT_INPUT_LOCATOR);
    type(RECIPIENT_INPUT_LOCATOR, recipient);
    sendKeys(RECIPIENT_INPUT_LOCATOR, Keys.ENTER);
    return this;
  }

  public MailDialogPage typeSubject(String subject) {
    click(SUBJECT_INPUT_LOCATOR);
    type(SUBJECT_INPUT_LOCATOR, subject);
    return this;
  }

  public MailDialogPage typeBody(String body) {
    click(MAIL_BODY_INPUT);
    type(MAIL_BODY_INPUT, body);
    return this;
  }

  public MailDialogPage clickCloseButton() {
    clickJs(CLOSE_MAIL_BUTTON_LOCATOR);
    implicitlyWait();
    return this;
  }

  public void clickSendButton(){
    click(SEND_MAIL_BUTTON_LOCATOR);
  }

  public String getRecipientText(String recipient){
    return waitVisibilityOfElementLocated(
        By.xpath(String.format(MAIL_SUBJECT_TEXT_PATTERN, recipient))
    ).getText();
  }

  public String getSubjectTitleValue() {
    return waitVisibilityOfElementLocated(SUBJECT_INPUT_LOCATOR).getAttribute("value");
  }

  public String getBodyText() {
    return waitVisibilityOfElementLocated(MAIL_BODY_INPUT).getText();
  }

  public boolean isMailDialogDisplayed(){
    return waitVisibilityOfElementLocated(MAIL_DIALOG).isDisplayed();
  }

  public void waitMailDialogToBeOpened(){
    waitVisibilityOfElementLocated(MAIL_DIALOG);
  }

  public void waitMailDialogToBeClosed(){
    waitInvisibilityOfElementLocated((MAIL_DIALOG));
  }
}
