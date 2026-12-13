package Pages;

import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import Base.BasePage;

public class RegisterPage extends BasePage {

    private By registerLink = By.linkText("Register");
    private By firstName = By.id("customer.firstName");
    private By lastName = By.id("customer.lastName");
    private By street = By.id("customer.address.street");
    private By city = By.id("customer.address.city");
    private By state = By.id("customer.address.state");
    private By zipCode = By.id("customer.address.zipCode");
    private By phone = By.id("customer.phoneNumber");
    private By ssn = By.id("customer.ssn");
    private By username = By.id("customer.username");
    private By password = By.id("customer.password");
    private By confirmPassword = By.id("repeatedPassword");
    private By registerBtn = By.xpath("//input[@value='Register']");
    private By welcomeHeading = By.xpath("//h1[contains(text(),'Welcome')]");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @SuppressWarnings("rawtypes")
    public void registerNewUser(Map userData, String uniqueUsername) {
        click(registerLink);
        type(firstName, String.valueOf(userData.get("firstName")));
        type(lastName, String.valueOf(userData.get("lastName")));
        type(street, String.valueOf(userData.get("street")));
        type(city, String.valueOf(userData.get("city")));
        type(state, String.valueOf(userData.get("state")));
        type(zipCode, String.valueOf(userData.get("zipCode")));
        type(phone, String.valueOf(userData.get("phone")));
        type(ssn, String.valueOf(userData.get("ssn")));
        type(username, uniqueUsername);
        type(password, String.valueOf(userData.get("password")));
        type(confirmPassword, String.valueOf(userData.get("password")));
        click(registerBtn);
    }

    public boolean isRegistrationSuccessful() {
        return isDisplayed(welcomeHeading);
    }
}