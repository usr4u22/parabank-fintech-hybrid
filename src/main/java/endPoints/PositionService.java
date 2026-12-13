package endPoints;

import java.util.Map;
import Base.BaseService;
import io.restassured.response.Response;

public class PositionService extends BaseService {
    public Response getPositionsForCustomer(String customerId) {
        return getWithPathParams(BASE_PATH + "/customers/{customerId}/positions", Map.of("customerId", customerId));
    }
    public Response getPositionById(String positionId) {
        return getWithPathParams(BASE_PATH + "/positions/{positionId}", Map.of("positionId", positionId));
    }
    public Response getPositionHistory(String positionId, String startDate, String endDate) {
        return getWithPathParams(BASE_PATH + "/positions/{positionId}/{startDate}/{endDate}", Map.of("positionId", positionId, "startDate", startDate, "endDate", endDate));
    }
    public Response buyPosition(String customerId, String accountId, String name, String symbol, int shares, double pricePerShare) {
        return postWithPathAndQueryParams(BASE_PATH + "/customers/{customerId}/buyPosition",
                Map.of("customerId", customerId),
                Map.of("accountId", accountId, "name", name, "symbol", symbol, "shares", shares, "pricePerShare", pricePerShare));
    }
    public Response sellPosition(String customerId, String accountId, String positionId, int shares, double pricePerShare) {
        return postWithPathAndQueryParams(BASE_PATH + "/customers/{customerId}/sellPosition",
                Map.of("customerId", customerId),
                Map.of("accountId", accountId, "positionId", positionId, "shares", shares, "pricePerShare", pricePerShare));
    }
}