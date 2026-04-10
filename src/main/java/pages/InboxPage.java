package pages;

import org.openqa.selenium.By;

public class InboxPage extends AbstractPage{

  private static final By ACCOUNT_AVATAR_LOCATOR =
      By.cssSelector("button#ybarAccountMenu");
  private static final By ACCOUNT_MENU_OPENER =
      By.cssSelector("label#ybarAccountMenuOpener");
  private static final By ACCOUNT_MENU_BODY =
      By.cssSelector("div#ybarAccountMenuBody");
  private static final By LOGOUT_BUTTON_LOCATOR =
      By.cssSelector("div#ybarAccountMenuBody a#profile-signout-link");
  private static final By DRAFTS_FOLDER_LOCATOR =
      By.cssSelector("a[role='button'][aria-label='Drafts']");
  private static final By SENT_FOLDER_LOCATOR =
      By.cssSelector("a[role='button'][aria-label='Sent']");

  public boolean isPageLoaded() {
    return isPageLoaded(ACCOUNT_AVATAR_LOCATOR);
  }

  public MailFolderPage openDrafts(){
    click(DRAFTS_FOLDER_LOCATOR);
    implicitlyWait();
    return new MailFolderPage();
  }

  public MailFolderPage openSent(){
    click(SENT_FOLDER_LOCATOR);
    implicitlyWait();
    return new MailFolderPage();
  }

  public InboxPage clickJsAccountMenuOpener(){
    clickJs(ACCOUNT_MENU_OPENER);
    waitVisibilityOfElementLocated(ACCOUNT_MENU_BODY);
    return this;
  }

  public InboxPage clickJsLogoutButton(){
    clickJs(LOGOUT_BUTTON_LOCATOR);
    return this;
  }

}
