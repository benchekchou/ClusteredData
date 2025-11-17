### ClusteredData Warehouse — FX Deals Import Service

This project implements a simple FX deals ingestion service for Bloomberg-like feeds. It accepts a CSV file of deal rows, validates each row, and persists valid deals into a PostgreSQL database. It guarantees idempotency (no duplicate import of the same deal) and processes each row independently (no rollback of the entire file when a row fails).

#### Features
- REST endpoint to upload CSV of deals
- Row-level validation (structure and field validations)
- Idempotency via unique external `dealUniqueId`
- No global rollback: each row saved in its own transaction; invalid/duplicate rows are skipped and reported
- PostgreSQL storage (with Docker Compose for local dev)
- Unit test coverage for the core import behavior
- Sample CSV file to try immediately

#### Data model
- dealUniqueId (unique, required)
- fromCurrency (3-letter ISO, required)
- toCurrency (3-letter ISO, required)
- timestamp (ISO or common date-time formats, required)
- amount (positive decimal, up to 6 fractional digits, required)

See `src/main/java/hamza/patient/net/clustereddata/entities/Deal.java` for validation constraints.

#### API
- POST `/api/deals/upload` — multipart form upload with part name `file`
- GET `/api/deals` — list all imported deals

Example using curl (once the app is running):
```
curl -F "file=@sample/deals.csv" http://localhost:8080/api/deals/upload
curl http://localhost:8080/api/deals
```

The upload response returns a JSON summary like:
```
{
  "totalRows": 5,
  "inserted": 2,
  "skippedDuplicate": 1,
  "invalid": 2,
  "errors": [ {"rowNumber": 5, "message": "...", "rowContent": "..." } ]
}
```

#### Run locally (without Docker)
Requirements: Java 17, Maven, PostgreSQL.

1. Configure DB in `src/main/resources/application.properties` or via env vars:
   - `DB_URL` (default `jdbc:postgresql://localhost:5432/clustered`)
   - `DB_USERNAME` (default `postgres`)
   - `DB_PASSWORD` (default `postgres`)
2. Start the app:
```
./mvnw spring-boot:run
```
3. Upload sample:
```
curl -F "file=@sample/deals.csv" http://localhost:8080/api/deals/upload
```

#### Run with Docker Compose
Requirements: Docker, Docker Compose.

Build and start services:
```
docker compose up --build
```
Then upload:
```
curl -F "file=@sample/deals.csv" http://localhost:8080/api/deals/upload
```
Stop:
```
docker compose down -v
```

#### Makefile (optional convenience)
A `Makefile` is provided for common tasks:
- `make build` — build jar
- `make test` — run tests
- `make run` — run app locally
- `make docker-up` — build and start docker compose
- `make docker-down` — stop and remove docker compose

#### Testing
Run:
```
./mvnw test
```
A sample test resides at `src/test/java/.../services/DealServicesTest.java` and verifies:
- valid rows are inserted
- duplicates are skipped
- invalid rows don’t break the import and are counted

#### Notes and assumptions
- CSV parsing is simple (comma-split), without quoted fields support to keep the example concise.
- Timestamp formats supported: ISO (`yyyy-MM-dd'T'HH:mm:ss`), `yyyy-MM-dd HH:mm:ss`, `yyyy/MM/dd HH:mm:ss`.
- For a production system, consider using a robust CSV parser, stricter error schemas, observability, retry policies, and batch size management.
