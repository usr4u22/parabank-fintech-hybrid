package StepDefinitions;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;

import Context.TestContext;
import Payloads.Address;
import Payloads.Payee;
import utils.ExcelReader;
import endPoints.AccountService;
import endPoints.CustomerService;
import endPoints.LoanService;
import endPoints.MiscService;
import endPoints.PositionService;
import endPoints.TransactionService;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ApiSteps {

    private TestContext context;
    private MiscService miscService = new MiscService();
    private AccountService accountService = new AccountService();
    private CustomerService customerService = new CustomerService();
    private TransactionService transactionService = new TransactionService();
    private LoanService loanService = new LoanService();
    private PositionService positionService = new PositionService();

    public ApiSteps(TestContext context) {
        this.context = context;
    }

    @Given("user authenticates via API with {string} and {string}")
    public void authenticateApi(String user, String pass) {
        context.response = miscService.login(user, pass);
        Assert.assertEquals(context.response.getStatusCode(), 200);
        context.customerId = extractValue("customer.id", "id");
    }

    @Given("user fetches customer bank accounts via API")
    public void fetchCustomerAccounts() {
        context.response = accountService.getCustomerAccounts(context.customerId);
        Assert.assertEquals(context.response.getStatusCode(), 200);
        context.primaryAccountId = extractValue("accounts.account[0].id", "[0].id");
    }

    @Then("the API status code should be {int}")
    public void verifyStatusCode(int expectedCode) {
        Assert.assertEquals(context.response.getStatusCode(), expectedCode,
                "Unexpected status! Body: " + context.response.asString());
    }

    // --- MiscService ---
    @When("user sets system parameter {string} to {string} via MiscService")
    public void setParam(String key, String val) {
        context.response = miscService.setParameter(key, val);
    }

    @When("user toggles JMS listener startup and shutdown via MiscService")
    public void toggleJms() {
        Assert.assertEquals(miscService.shutdownJmsListener().getStatusCode(), 200);
        context.response = miscService.startupJmsListener();
    }

    // --- AccountService ---
    @When("user fetches details for primary account via AccountService")
    public void getAccountById() {
        context.response = accountService.getAccountById(context.primaryAccountId);
    }

    @When("user creates a new savings account via AccountService")
    public void createSavingsAccount() {
        context.response = accountService.createAccount(context.customerId, 1, context.primaryAccountId);
        context.savingsAccountId = extractValue("account.id", "id");
    }

    @When("user deposits {double} into primary account via AccountService")
    public void deposit(double amount) {
        context.response = accountService.deposit(context.primaryAccountId, amount);
    }

    @When("user withdraws {double} from primary account via AccountService")
    public void withdraw(double amount) {
        context.response = accountService.withdraw(context.primaryAccountId, amount);
    }

    @When("user transfers {double} from primary account to savings account via AccountService")
    public void transfer(double amount) {
        context.response = accountService.transferFunds(context.primaryAccountId, context.savingsAccountId, amount);
    }

    @When("user pays bill of {double} to payee {string} via AccountService")
    public void billPay(double amount, String payeeName) {
        Payee payee = new Payee(payeeName, new Address("101 Main St", "Gurugram", "HR", "122001"), "9876543210", 554433);
        context.response = accountService.billPay(context.primaryAccountId, amount, payee);
    }

    // --- CustomerService ---
    @When("user fetches customer profile details via CustomerService")
    public void getCustomerDetails() {
        context.response = customerService.getCustomerDetails(context.customerId);
    }

    @When("user updates customer city to {string} and phone to {string} via CustomerService")
    public void updateCustomer(String city, String phone) {
        Map<String, String> details = new HashMap<>();
        details.put("firstName", "John");
        details.put("lastName", "Smith");
        details.put("street", "1431 Main St");
        details.put("city", city);
        details.put("state", "CA");
        details.put("zipCode", "90210");
        details.put("phoneNumber", phone);
        details.put("ssn", "123-45-6789");
        details.put("username", "john");
        details.put("password", "demo");

        context.response = customerService.updateCustomerInfo(context.customerId, details);
    }

    // --- TransactionService ---
    @When("user fetches all transactions for primary account via TransactionService")
    public void getAllTransactions() {
        context.response = transactionService.getTransactionsForAccount(context.primaryAccountId);
        context.transactionId = extractValue("transactions.transaction[0].id", "[0].id");
    }

    @When("user fetches transactions by amount {double} via TransactionService")
    public void getTxByAmount(double amount) {
        context.response = transactionService.getTransactionsByAmount(context.primaryAccountId, amount);
    }

    @When("user fetches transactions on current date via TransactionService")
    public void getTxOnDate() {
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MM-dd-yyyy"));
        context.response = transactionService.getTransactionsOnDate(context.primaryAccountId, today);
    }

    @When("user fetches transactions by date range via TransactionService")
    public void getTxByDateRange() {
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MM-dd-yyyy"));
        String yesterday = LocalDate.now().minusDays(1).format(DateTimeFormatter.ofPattern("MM-dd-yyyy"));
        context.response = transactionService.getTransactionsByDateRange(context.primaryAccountId, yesterday, today);
    }

    @When("user fetches transactions for month {string} and type {string} via TransactionService")
    public void getTxByMonthAndType(String month, String type) {
        context.response = transactionService.getTransactionsByMonthAndType(context.primaryAccountId, month, type);
    }

    @When("user fetches single transaction details by extracted transactionId via TransactionService")
    public void getTxById() {
        context.response = transactionService.getTransactionById(context.transactionId);
    }

    // --- LoanService ---
    @When("user requests a loan of {double} with down payment {double} via LoanService")
    public void requestLoan(double amount, double downPayment) {
        context.response = loanService.requestLoan(context.customerId, amount, downPayment, context.primaryAccountId);
    }

    @SuppressWarnings("rawtypes")
    @When("user requests loan from Excel sheet {string} at row {int}")
    public void requestLoanFromExcel(String sheetName, int rowIndex) {
        var data = ExcelReader.getSheetData("src/test/resources/testdata/ParaBankData.xlsx", sheetName);
        Map row = (Map) data.get(rowIndex);

        double loanAmt = Double.parseDouble(String.valueOf(row.get("loanAmount")));
        double downPay = Double.parseDouble(String.valueOf(row.get("downPayment")));
        context.response = loanService.requestLoan(context.customerId, loanAmt, downPay, context.primaryAccountId);
    }	

    // --- PositionService ---
    @When("user buys {int} shares of {string} symbol {string} at {double} via PositionService")
    public void buyPosition(int shares, String name, String symbol, double price) {
        context.response = positionService.buyPosition(context.customerId, context.primaryAccountId, name, symbol, shares, price);
    }

    @When("user fetches all positions for customer via PositionService")
    public void getPositions() {
        context.response = positionService.getPositionsForCustomer(context.customerId);
        context.positionId = extractValue("positions.position[0].positionId", "[0].positionId");
    }

    @When("user fetches position details and history by positionId via PositionService")
    public void getPositionDetailsAndHistory() {
        Assert.assertEquals(positionService.getPositionById(context.positionId).getStatusCode(), 200);
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MM-dd-yyyy"));
        String lastWeek = LocalDate.now().minusDays(7).format(DateTimeFormatter.ofPattern("MM-dd-yyyy"));
        context.response = positionService.getPositionHistory(context.positionId, lastWeek, today);
    }

    @When("user sells {int} shares of position at {double} via PositionService")
    public void sellPosition(int shares, double price) {
        context.response = positionService.sellPosition(context.customerId, context.primaryAccountId, context.positionId, shares, price);
    }

    @Then("transaction history API should show amount {double} for primary account")
    public void verifyTransactionApi(double amount) {
        context.response = transactionService.getTransactionsByAmount(context.primaryAccountId, amount);
        Assert.assertEquals(context.response.getStatusCode(), 200);
    }

    private String extractValue(String xmlPath, String jsonPath) {
        return context.response.getContentType().contains("xml")
                ? context.response.xmlPath().getString(xmlPath)
                : context.response.jsonPath().getString(jsonPath);
    }
}