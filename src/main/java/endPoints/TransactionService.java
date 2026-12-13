package endPoints;

import java.util.Map;
import Base.BaseService;
import io.restassured.response.Response;

public class TransactionService extends BaseService {
    public Response getTransactionById(String transactionId) {
        return getWithPathParams(BASE_PATH + "/transactions/{transactionId}", Map.of("transactionId", transactionId));
    }
    public Response getTransactionsForAccount(String accountId) {
        return getWithPathParams(BASE_PATH + "/accounts/{accountId}/transactions", Map.of("accountId", accountId));
    }
    public Response getTransactionsByAmount(String accountId, double amount) {
        return getWithPathParams(BASE_PATH + "/accounts/{accountId}/transactions/amount/{amount}", Map.of("accountId", accountId, "amount", amount));
    }
    public Response getTransactionsByMonthAndType(String accountId, String month, String type) {
        return getWithPathParams(BASE_PATH + "/accounts/{accountId}/transactions/month/{month}/type/{type}", Map.of("accountId", accountId, "month", month, "type", type));
    }
    public Response getTransactionsByDateRange(String accountId, String fromDate, String toDate) {
        return getWithPathParams(BASE_PATH + "/accounts/{accountId}/transactions/fromDate/{fromDate}/toDate/{toDate}", Map.of("accountId", accountId, "fromDate", fromDate, "toDate", toDate));
    }
    public Response getTransactionsOnDate(String accountId, String onDate) {
        return getWithPathParams(BASE_PATH + "/accounts/{accountId}/transactions/onDate/{onDate}", Map.of("accountId", accountId, "onDate", onDate));
    }
}