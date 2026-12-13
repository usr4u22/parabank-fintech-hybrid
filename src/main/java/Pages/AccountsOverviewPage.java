// AccountsOverviewPage.java
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import Base.BasePage;

public class AccountsOverviewPage extends BasePage {
    private By heading = By.xpath("//h1[contains(text(),'Accounts Overview')]");
    private By accountsTable = By.id("accountTable");
    private By transferFundsLink = By.linkText("Transfer Funds");

    public AccountsOverviewPage(WebDriver driver) { super(driver); }

    public boolean isOverviewVisible() { return isDisplayed(heading); }
    public boolean hasAccount(String accountId) { return getText(accountsTable).contains(accountId); }
    public TransferFundsPage goToTransferFunds() {
        click(transferFundsLink);
        return new TransferFundsPage(driver);
    }
}