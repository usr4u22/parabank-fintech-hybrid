package endPoints;

import java.util.Map;
import Base.BaseService;
import io.restassured.response.Response;

public class CustomerService extends BaseService {
    public Response getCustomerDetails(String customerId) {
        return getWithPathParams(BASE_PATH + "/customers/{customerId}", Map.of("customerId", customerId));
    }
    public Response updateCustomerInfo(String customerId, Map<String, ?> updatedDetails) {
        return postWithPathAndQueryParams(BASE_PATH + "/customers/update/{customerId}", Map.of("customerId", customerId), updatedDetails);
    }
}