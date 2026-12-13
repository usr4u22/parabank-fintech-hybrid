// UpdateProfilePage.java
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import Base.BasePage;

public class UpdateProfilePage extends BasePage {
    private By updateProfileLink = By.linkText("Update Contact Info");
    private By phoneInput = By.id("customer.phoneNumber");
    private By updateProfileBtn = By.xpath("//input[@value='Update Profile']");
    private By profileUpdatedHeading = By.xpath("//h1[contains(text(),'Profile Updated')]");

    public UpdateProfilePage(WebDriver driver) { super(driver); }

    public void updatePhoneNumber(String newPhone) {
        click(updateProfileLink);
        type(phoneInput, newPhone);
        click(updateProfileBtn);
    }

    public boolean isProfileUpdated() { return isDisplayed(profileUpdatedHeading); }
}