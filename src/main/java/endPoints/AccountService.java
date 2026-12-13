package endPoints;

import java.util.HashMap;
import java.util.Map;
import Base.BaseService;
import Payloads.Payee;
import io.restassured.response.Response;

public class AccountService extends BaseService {
	public Response getAccountById(String accountId) {
		return getWithPathParams(BASE_PATH + "/accounts/{accountId}", Map.of("accountId", accountId));
	}

	public Response getCustomerAccounts(String customerId) {
		return getWithPathParams(BASE_PATH + "/customers/{customerId}/accounts", Map.of("customerId", customerId));
	}

	public Response createAccount(String customerId, int newAccountType, String fromAccountId) {
		return postWithQueryParams(BASE_PATH + "/createAccount",
				Map.of("customerId", customerId, "newAccountType", newAccountType, "fromAccountId", fromAccountId));
	}

	public Response deposit(String accountId, double amount) {
		return postWithQueryParams(BASE_PATH + "/deposit", Map.of("accountId", accountId, "amount", amount));
	}

	public Response withdraw(String accountId, double amount) {
		return postWithQueryParams(BASE_PATH + "/withdraw", Map.of("accountId", accountId, "amount", amount));
	}

	public Response transferFunds(String fromAccountId, String toAccountId, double amount) {
		return postWithQueryParams(BASE_PATH + "/transfer",
				Map.of("fromAccountId", fromAccountId, "toAccountId", toAccountId, "amount", amount));
	}

	public Response billPay(String accountId, double amount, Payee payee) {
		Map<String, Object> queryParams = new HashMap<>();
		queryParams.put("accountId", accountId);
		queryParams.put("amount", amount);
		return postWithQueryAndBody(BASE_PATH + "/billpay", queryParams, payee);
	}
}