package tests;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Utils.ExcelReader;
import endPoints.AccountService;
import endPoints.LoanService;
import endPoints.MiscService;
import io.restassured.response.Response;

public class LoanDataDrivenTest {

    @DataProvider(name = "excelLoanData", parallel = true)
    public Object[][] getLoanTestData() {
        var sheetData = ExcelReader.getSheetData(
                "src/test/resources/testdata/ParaBankData.xlsx", "LoanData");

        Object[][] testData = new Object[sheetData.size()][1];
        for (int i = 0; i < sheetData.size(); i++) {
            testData[i][0] = sheetData.get(i);
        }
        return testData;
    }

    @SuppressWarnings("rawtypes")
    @Test(dataProvider = "excelLoanData")
    public void verifyLoanEligibilityApi(Map rowData) {
        MiscService misc = new MiscService();
        AccountService accountService = new AccountService();
        LoanService loanService = new LoanService();

        Response loginRes = misc.login(
                rowData.get("username").toString(),
                rowData.get("password").toString());

        String customerId = loginRes.getContentType().contains("xml")
                ? loginRes.xmlPath().getString("customer.id")
                : loginRes.jsonPath().getString("id");

        Response accRes = accountService.getCustomerAccounts(customerId);
        String accountId = accRes.getContentType().contains("xml")
                ? accRes.xmlPath().getString("accounts.account[0].id")
                : accRes.jsonPath().getString("[0].id");

        Response loanRes = loanService.requestLoan(
                customerId,
                Double.parseDouble(rowData.get("loanAmount").toString()),
                Double.parseDouble(rowData.get("downPayment").toString()),
                accountId
        );

        Assert.assertEquals(loanRes.getStatusCode(), 200);
    }
}