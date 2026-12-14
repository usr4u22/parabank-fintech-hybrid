package StepDefinitions;

import java.util.List;
import java.util.Map;
import org.openqa.selenium.By;
import org.testng.Assert;

import Base.DriverFactory;
import Context.TestContext;
import Pages.AccountsOverviewPage;
import Pages.BillPayPage;
import Pages.FindTransactionsPage;
import Pages.LoginPage;
import Pages.OpenNewAccountPage;
import Pages.RegisterPage;
import Pages.RequestLoanPage;
import Pages.TransferFundsPage;
import Pages.UpdateProfilePage;
import utils.ConfigReader;
import utils.ExcelReader;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class UiSteps {

    private TestContext context;
    private RegisterPage registerPage;
    private LoginPage loginPage;
    private AccountsOverviewPage overviewPage;
    private OpenNewAccountPage openAccountPage;
    private TransferFundsPage transferPage;
    private BillPayPage billPayPage;
    private FindTransactionsPage findTxPage;
    private UpdateProfilePage updateProfilePage;
    private RequestLoanPage requestLoanPage;

    public UiSteps(TestContext context) {
        this.context = context;
    }

    @Given("user opens ParaBank web application")
    public void openWebApp() {
        DriverFactory.getDriver().get(ConfigReader.get("baseUrl") + "/parabank/index.htm");
        registerPage = new RegisterPage(DriverFactory.getDriver());
        loginPage = new LoginPage(DriverFactory.getDriver());
    }

    @SuppressWarnings("rawtypes")
    @When("user registers a new customer on Register Page with details:")
    public void registerUserFromFeature(DataTable dataTable) {
        List rows = dataTable.asMaps(String.class, String.class);
        Map userData = (Map) rows.get(0);
        String uniqueUser = String.valueOf(userData.get("usernamePrefix")) + "_" + System.currentTimeMillis();
        registerPage.registerNewUser(userData, uniqueUser);
    }

    @SuppressWarnings("rawtypes")
    @When("user registers customer from Excel sheet {string} at row {int}")
    public void registerUserFromExcel(String sheetName, int rowIndex) {
        List data = ExcelReader.getSheetData("src/test/resources/testdata/ParaBankData.xlsx", sheetName);
        Map userData = (Map) data.get(rowIndex);
        String uniqueUser = String.valueOf(userData.get("usernamePrefix")) + "_" + System.currentTimeMillis();
        registerPage.registerNewUser(userData, uniqueUser);
    }

    @Then("Registration welcome confirmation should be displayed")
    public void verifyRegistration() {
        Assert.assertTrue(registerPage.isRegistrationSuccessful(), "Registration welcome message missing!");
    }

    @When("user logs into ParaBank web application with {string} and {string}")
    public void loginWeb(String user, String pass) {
        overviewPage = loginPage.login(user, pass);
    }

    @Then("Accounts Overview page and balance table should be visible")
    public void verifyAccountsOverview() {
        Assert.assertTrue(overviewPage.isOverviewVisible(), "Accounts Overview heading missing!");
    }

    @Then("Accounts Overview UI should display the newly created savings account")
    public void verifyHybridAccountInUi() {
        Assert.assertTrue(overviewPage.isOverviewVisible(), "Accounts Overview heading missing!");
        Assert.assertTrue(overviewPage.hasAccount(context.savingsAccountId), "Savings account not found on UI!");
    }

    @When("user opens a new {string} account on Open New Account Page")
    public void openNewAccount(String type) {
        context.primaryAccountId = DriverFactory.getDriver()
                .findElement(By.xpath("//table[@id='accountTable']//tbody/tr[1]/td[1]/a")).getText();
        openAccountPage = new OpenNewAccountPage(DriverFactory.getDriver());
        context.uiNewAccountId = openAccountPage.openAccount(type);
    }

    @Then("a valid new account number should be generated on UI")
    public void verifyNewAccountGenerated() {
        Assert.assertNotNull(context.uiNewAccountId, "New account ID was null!");
        Assert.assertFalse(context.uiNewAccountId.isEmpty(), "New account ID was empty!");
    }

    @When("user transfers {string} from primary account to newly opened UI account")
    public void transferFunds(String amount) {
        transferPage = overviewPage.goToTransferFunds();
        transferPage.transferMoney(amount, context.primaryAccountId, context.uiNewAccountId);
    }

    @When("user transfers {string} from primary account to savings account on UI")
    public void transferFundsHybrid(String amount) {
        transferPage = overviewPage.goToTransferFunds();
        transferPage.transferMoney(amount, context.primaryAccountId, context.savingsAccountId);
    }

    @Then("Transfer Complete confirmation should appear on UI")
    public void verifyTransfer() {
        Assert.assertTrue(transferPage.isTransferSuccessful(), "Transfer Complete heading missing!");
    }

    @When("user submits bill payment of {string} to {string} account {string} on Bill Pay Page")
    public void payBill(String amount, String payee, String accNum) {
        billPayPage = new BillPayPage(DriverFactory.getDriver());
        billPayPage.payBill(payee, accNum, amount);
    }

    @Then("Bill Payment Complete confirmation should appear on UI")
    public void verifyBillPay() {
        Assert.assertTrue(billPayPage.isBillPaymentComplete(), "Bill Payment Complete heading missing!");
    }

    @When("user searches transactions by amount {string} on Find Transactions Page")
    public void findTransactions(String amount) {
        findTxPage = new FindTransactionsPage(DriverFactory.getDriver());
        findTxPage.searchByAmount(amount);
    }

    @Then("Transaction Results table should be displayed on UI")
    public void verifyFindTransactions() {
        Assert.assertTrue(findTxPage.areResultsDisplayed(), "Transaction results table missing!");
    }

    @When("user updates phone number to {string} on Update Contact Info Page")
    public void updateProfile(String phone) {
        updateProfilePage = new UpdateProfilePage(DriverFactory.getDriver());
        updateProfilePage.updatePhoneNumber(phone);
    }

    @Then("Profile Updated confirmation should appear on UI")
    public void verifyProfileUpdated() {
        Assert.assertTrue(updateProfilePage.isProfileUpdated(), "Profile Updated heading missing!");
    }

    @When("user applies for a loan of {string} with down payment {string} on Request Loan Page")
    public void applyLoan(String amount, String downPayment) {
        requestLoanPage = new RequestLoanPage(DriverFactory.getDriver());
        requestLoanPage.applyForLoan(amount, downPayment);
    }

    @Then("Loan Request Processed status should be displayed on UI")
    public void verifyLoanProcessed() {
        String status = DriverFactory.getDriver().findElement(By.id("loanStatus")).getText();
        Assert.assertTrue(status.equalsIgnoreCase("Approved") || status.equalsIgnoreCase("Denied"),
                "Unexpected loan status: " + status);
    }
}