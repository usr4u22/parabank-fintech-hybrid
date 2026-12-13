// OpenNewAccountPage.java
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import Base.BasePage;

public class OpenNewAccountPage extends BasePage {
    private By openAccountLink = By.linkText("Open New Account");
    private By accountTypeDropdown = By.id("type");
    private By openAccountBtn = By.xpath("//input[@value='Open New Account']");
    private By accountOpenedHeading = By.xpath("//h1[contains(text(),'Account Opened!')]");
    private By newAccountIdText = By.id("newAccountId");

    public OpenNewAccountPage(WebDriver driver) { super(driver); }

    public String openAccount(String accountType) {
        click(openAccountLink);
        selectByVisibleText(accountTypeDropdown, accountType);
        click(openAccountBtn);
        isDisplayed(accountOpenedHeading);
        return getText(newAccountIdText);
    }
}