# Allo Bank Backend Developer Take-Home Test

## Setup / Run Instructions
### Prerequisites
- Java 17+
- Maven 3+

### Clone Repository
```bash
git clone <your-repo-url>
cd allo-backend-test
```

### Build Project
```bash
mvn clean install
```

### Run The Application
```bash
mvn spring-boot:run
```
The API will start at http://localhost:7878

### API Endpoint Usage
```bash
mvn spring-boot:run
```
### 1. Latest IDR Rates
```bash
curl http://localhost:7878/api/finance/data/latest_idr_rates
```
### 2. Historical IDR→USD Rates
```bash
curl http://localhost:7878/api/finance/data/historical_idr_usd
```
### 3. Supported Currencies
```bash
curl http://localhost:7878/api/finance/data/supported_currencies
```

### Personalization Note
GitHub Username: dinihanifia
Calculated Spread Factor: 0.0014

## 🛠️ Architectural Rationale
### Polymorphism Justification (Strategy Pattern)
Instead of using conditional if/else blocks in the controller or service, the Strategy Pattern was applied:
- Each resource type (latest_idr_rates, historical_idr_usd, supported_currencies) has its own IDRDataFetcher implementation.
- This allows extensibility: adding new resource types requires implementing a new strategy, without modifying existing code.
- Improves maintainability: reduces complex branching logic and centralizes resource-specific processing.

### Client Factory
- FrankfurterClient is created using a custom FactoryBean<WebClient>.
- Advantages:
   - Externalizes API configuration (baseUrl, timeout) via properties.
   - Ensures singleton and thread-safe client initialization.
   - Provides flexibility for future enhancements (e.g., custom headers, connection pooling).
- Using @Bean alone would require configuration logic scattered in configuration classes and would not support advanced pre-configuration as cleanly.

### Startup Runner Choice (ApplicationRunner)
- ApplicationRunner fetches all data once at startup and populates an immutable in-memory store.
- Advantages over @PostConstruct:
   - Spring guarantees all beans are fully initialized before ApplicationRunner executes.
   - Handles exceptions more gracefully during startup.
   - Supports asynchronous initialization and complex dependency injection.
- Ensures endpoint requests do not trigger API calls repeatedly, improving performance and reliability.
