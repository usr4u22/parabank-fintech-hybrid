// TransferFundsPage.java
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import Base.BasePage;

public class TransferFundsPage extends BasePage {
    private By amountInput = By.id("amount");
    private By fromAccountDropdown = By.id("fromAccountId");
    private By toAccountDropdown = By.id("toAccountId");
    private By transferButton = By.xpath("//input[@value='Transfer']");
    private By confirmationHeading = By.xpath("//h1[contains(text(),'Transfer Complete!')]");

    public TransferFundsPage(WebDriver driver) { super(driver); }

    public void transferMoney(String amount, String fromAcc, String toAcc) {
        type(amountInput, amount);
        selectByVisibleText(fromAccountDropdown, fromAcc);
        selectByVisibleText(toAccountDropdown, toAcc);
        click(transferButton);
    }

    public boolean isTransferSuccessful() { return isDisplayed(confirmationHeading); }
}