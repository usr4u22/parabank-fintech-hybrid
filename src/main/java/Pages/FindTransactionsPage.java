// FindTransactionsPage.java
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import Base.BasePage;

public class FindTransactionsPage extends BasePage {
    private By findTxLink = By.linkText("Find Transactions");
    private By amountInput = By.id("amount");
    private By findByAmountBtn = By.id("findByAmount");
    private By resultsHeading = By.xpath("//h1[contains(text(),'Transaction Results')]");
    private By resultsTable = By.id("transactionTable");

    public FindTransactionsPage(WebDriver driver) { super(driver); }

    public void searchByAmount(String amount) {
        click(findTxLink);
        type(amountInput, amount);
        click(findByAmountBtn);
    }

    public boolean areResultsDisplayed() { return isDisplayed(resultsHeading) && isDisplayed(resultsTable); }
}