# Spring Boot microservices

A two-service catalog and order lab illustrating REST service boundaries and failure handling.

## Features
- Catalog service on port 8081
- Order service on port 8082
- Service-to-service HTTP lookup and bounded timeouts
- Validation and upstream failure mapping

## Project structure
- `catalog/` — independent catalog service
- `orders/` — independent order service
- `pom.xml` — multi-module build

## Local setup and verification

```sh
mvn -B test
mvn -pl catalog spring-boot:run
# In another terminal:
mvn -pl orders spring-boot:run
# In a third terminal:
curl http://localhost:8081/products
curl -X POST http://localhost:8082/orders -H "Content-Type: application/json" -d '{"productId":1,"quantity":2}'
```

## Quality and scope

The CI workflow executes the included tests on pushes and pull requests. See the Actions tab for actual run results. This is an AI-assisted original portfolio demonstration or learning project; it uses synthetic data and does not claim production deployment.

Java 21/Maven required. Orders are in-memory; authentication, persistence, service discovery, distributed tracing and deployment are deliberately out of scope.
