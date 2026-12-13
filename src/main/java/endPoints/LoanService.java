package endPoints;

import java.util.Map;
import Base.BaseService;
import io.restassured.response.Response;

public class LoanService extends BaseService {
    public Response requestLoan(String customerId, double amount, double downPayment, String fromAccountId) {
        return postWithQueryParams(BASE_PATH + "/requestLoan", Map.of("customerId", customerId, "amount", amount, "downPayment", downPayment, "fromAccountId", fromAccountId));
    }
}