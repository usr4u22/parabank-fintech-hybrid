// RequestLoanPage.java
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import Base.BasePage;

public class RequestLoanPage extends BasePage {
    private By requestLoanLink = By.linkText("Request Loan");
    private By loanAmountInput = By.id("amount");
    private By downPaymentInput = By.id("downPayment");
    private By applyNowBtn = By.xpath("//input[@value='Apply Now']");
    private By loanProcessedHeading = By.xpath("//h1[contains(text(),'Loan Request Processed')]");
    private By loanStatusText = By.id("loanStatus");

    public RequestLoanPage(WebDriver driver) { super(driver); }

    public String applyForLoan(String amount, String downPayment) {
        click(requestLoanLink);
        type(loanAmountInput, amount);
        type(downPaymentInput, downPayment);
        click(applyNowBtn);
        isDisplayed(loanProcessedHeading);
        return getText(loanStatusText);
    }
}