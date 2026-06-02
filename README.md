# REST API Automation Framework

A comprehensive REST API automation testing framework built with **RestAssured**, **TestNG**, and **Java**, demonstrating professional test automation best practices for API testing.

## 📋 Project Overview

This project showcases a production-grade REST API automation framework with:
- **Modular architecture** with clear separation of concerns
- **Data-driven testing** with reusable DTOs/Payloads
- **Centralized API endpoint management** via route classes
- **Professional logging** with SLF4J and Log4j2
- **Response validation utilities** for common assertions
- **TestNG listeners** for custom test execution tracking
- **Type-safe requests** using RestAssured and Jackson

## 🏗️ Project Structure

```
src/
├── test/
│   ├── java/
│   │   └── Automation/
│   │       ├── Base/
│   │       │   └── BaseTest.java              # Abstract base test class
│   │       ├── Listensers/
│   │       │   └── TestListener.java          # TestNG listener for test tracking
│   │       ├── Payloads/
│   │       │   └── OrderPayload.java          # DTO for order request/response
│   │       ├── Routes/
│   │       │   ├── StoreAPIRoutes.java        # Store API endpoints
│   │       │   └── Users/
│   │       │       └── UsersAPIRoutes.java    # User API endpoints
│   │       ├── Tests/
│   │       │   ├── StoreTests.java            # Store API test cases
│   │       │   └── UserTests.java             # User API test cases
│   │       └── Utilities/
│   │           ├── Constants.java             # Centralized constants
│   │           └── ResponseValidator.java     # Response validation utilities
│   └── resources/
│       └── log4j2.xml                         # Logging configuration
├── pom.xml                                     # Maven dependencies
└── README.md                                   # Project documentation
```

## 🔑 Key Features

### 1. **Base Test Class** (`Base/BaseTest.java`)
- Provides common setup/teardown for all tests
- Centralized logger configuration
- RestAssured initialization

### 2. **Constants Management** (`Utilities/Constants.java`)
- Centralized base URLs and endpoints
- HTTP headers and status codes
- Timeout configurations
- **Benefit**: Single source of truth for API configuration

### 3. **Data Transfer Objects** (`Payloads/OrderPayload.java`)
- Type-safe request/response objects
- Jackson annotations for JSON serialization
- Replaces hardcoded JSON strings
- **Benefit**: Better maintainability and refactoring support

### 4. **API Route Classes** (`Routes/`)
- Encapsulate API endpoints and HTTP methods
- Methods return `Response` objects for flexible validation
- Built-in logging for request/response tracking
- **Benefit**: Reusable across multiple test classes

Example:
```java
Response response = StoreAPIRoutes.placeOrder(orderPayload);
Response order = StoreAPIRoutes.getOrderById(orderId);
```

### 5. **Response Validators** (`Utilities/ResponseValidator.java`)
- `validateStatusCode()` - Verify HTTP status
- `validateFieldExists()` - Ensure field presence
- `validateFieldValue()` - Verify exact values
- `validateResponseNotEmpty()` - Check non-empty response
- `logResponse()` - Full response logging for debugging
- **Benefit**: Consistent, reusable assertions across tests

### 6. **Logging** (`log4j2.xml`)
- SLF4J + Log4j2 integration
- Dual output: Console + File logs (`logs/test-execution.log`)
- Different log levels per package
- **Benefit**: Full traceability of test execution

### 7. **TestNG Listener** (`Listensers/TestListener.java`)
- Custom test execution tracking
- Pass/fail/skip statistics
- Test duration metrics
- Detailed error logging
- **Benefit**: Rich test execution reports

## 🚀 Getting Started

### Prerequisites
- **Java 17+**
- **Maven 3.6+**

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd RestAPIAutomatiom
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

### Running Tests

**Run all tests:**
```bash
mvn test
```

**Run specific test class:**
```bash
mvn test -Dtest=StoreTests
mvn test -Dtest=UserTests
```

**Run specific test method:**
```bash
mvn test -Dtest=StoreTests#placeOrderAndRetrieve
```

**Generate test report:**
```bash
mvn test surefire-report:report
```

## 📊 Test Examples

### Example 1: Simple GET Request with Validation

```java
@Test(description = "Test to get available stock from store")
public void getAvailableStock() {
    // Call the API
    Response response = StoreAPIRoutes.getStoreInventory();
    
    // Validate response
    ResponseValidator.validateStatusCode(response, Constants.STATUS_OK);
    ResponseValidator.validateResponseNotEmpty(response);
}
```

### Example 2: Request-Response Flow (Extract ID and Use in Next Request)

```java
@Test(description = "Test to place an order and retrieve it using the order ID")
public void placeOrderAndRetrieve() {
    // Create order payload using DTO
    OrderPayload orderPayload = new OrderPayload(12345, 54321, 5, "2024-06-01T12:00:00.000Z", "placed", false);
    
    // Step 1: Place order via POST
    Response postResponse = StoreAPIRoutes.placeOrder(orderPayload);
    ResponseValidator.validateStatusCode(postResponse, Constants.STATUS_OK);
    
    // Step 2: Extract order ID from POST response
    int orderId = postResponse.jsonPath().getInt("id");
    
    // Step 3: Retrieve order using the extracted ID
    Response getResponse = StoreAPIRoutes.getOrderById(orderId);
    ResponseValidator.validateStatusCode(getResponse, Constants.STATUS_OK);
    ResponseValidator.validateFieldValue(getResponse, "id", orderId);
}
```

## 🛠️ Technology Stack

| Technology | Purpose | Version |
|-----------|---------|---------|
| **RestAssured** | REST API testing | 5.3.0 |
| **TestNG** | Test framework | 7.6.1 |
| **Jackson** | JSON serialization | 2.15.2 |
| **SLF4J** | Logging abstraction | 2.0.5 |
| **Log4j2** | Logging implementation | 2.18.0 |
| **Maven** | Build tool | 3.x |
| **Java** | Programming language | 17+ |

## 📈 Test Metrics

- **Test Classes**: 2 (StoreTests, UserTests)
- **Test Methods**: 3+
- **API Endpoints Covered**: 5+
- **Supported HTTP Methods**: GET, POST, PUT, DELETE
- **Response Validation Helpers**: 5+

## 🎯 Best Practices Implemented

✅ **Separation of Concerns**
- Tests, Routes, Utilities, and Payloads in separate packages

✅ **DRY Principle**
- Constants, base classes, and utility methods for reusability

✅ **Type Safety**
- DTOs instead of JSON strings

✅ **Logging & Traceability**
- Comprehensive logging at every step

✅ **Reusable Assertions**
- Common validation methods in ResponseValidator

✅ **Clean Code**
- Meaningful method names, proper documentation, clear structure

✅ **Maintainability**
- Centralized configuration, modular design

## 📝 Adding New Tests

### Step 1: Create a new Test Class
```java
public class PetTests extends BaseTest {
    @Test
    public void getPetById() {
        // Test implementation
    }
}
```

### Step 2: Add API Routes (if needed)
```java
public class PetAPIRoutes {
    public static Response getPetById(long petId) {
        return RestAssured.given()...get(Constants.BASE_URL + Constants.PET_ENDPOINT + "/" + petId);
    }
}
```

### Step 3: Create DTOs (if needed)
```java
public class PetPayload {
    // Fields and constructors
}
```

## 🔗 API Reference

### Store Endpoints
- `GET /store/inventory` - Get available inventory
- `POST /store/order` - Place a new order
- `GET /store/order/{orderId}` - Get order by ID
- `DELETE /store/order/{orderId}` - Delete order

### User Endpoints
- `GET /user/{username}` - Get user by username
- `POST /user` - Create user
- `PUT /user/{username}` - Update user
- `DELETE /user/{username}` - Delete user

## 📋 Logging Output

Logs are generated in two places:
- **Console**: Real-time test execution logs
- **File**: `logs/test-execution.log`

Sample log output:
```
2024-06-02 10:30:45.123 [main] INFO  Automation.Base.BaseTest - === Test Suite Started ===
2024-06-02 10:30:45.456 [main] INFO  Automation.Routes.StoreAPIRoutes - Calling POST: https://petstore.swagger.io/v2/store/order
2024-06-02 10:30:46.789 [main] INFO  Automation.Utilities.ResponseValidator - Status Code: 200
```

## 🤝 Contributing

1. Follow the existing code structure
2. Add tests for new API endpoints
3. Update Constants if adding new endpoints
4. Document your changes

## 📄 License

This project is for educational and demonstration purposes.

## 📞 Support

For questions or issues, please refer to the project documentation or contact the development team.

---

**Ready to integrate into resume?** ✅
- Comprehensive REST API automation framework
- Professional code structure and best practices
- Production-ready logging and error handling
- Scalable architecture for adding new tests
