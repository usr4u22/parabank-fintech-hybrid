// BillPayPage.java
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import Base.BasePage;

public class BillPayPage extends BasePage {
    private By billPayLink = By.linkText("Bill Pay");
    private By payeeName = By.name("payee.name");
    private By street = By.name("payee.address.street");
    private By city = By.name("payee.address.city");
    private By state = By.name("payee.address.state");
    private By zipCode = By.name("payee.address.zipCode");
    private By phone = By.name("payee.phoneNumber");
    private By account = By.name("payee.accountNumber");
    private By verifyAccount = By.name("verifyAccount");
    private By amount = By.name("amount");
    private By sendPaymentBtn = By.xpath("//input[@value='Send Payment']");
    private By billCompleteHeading = By.xpath("//h1[contains(text(),'Bill Payment Complete')]");

    public BillPayPage(WebDriver driver) { super(driver); }

    public void payBill(String name, String accNum, String billAmount) {
        click(billPayLink);
        type(payeeName, name); type(street, "45 Utility Rd"); type(city, "Noida");
        type(state, "UP"); type(zipCode, "201301"); type(phone, "9998887776");
        type(account, accNum); type(verifyAccount, accNum); type(amount, billAmount);
        click(sendPaymentBtn);
    }

    public boolean isBillPaymentComplete() { return isDisplayed(billCompleteHeading); }
}