APP_NAME=ClusteredData

.PHONY: build test run docker-up docker-down clean

build:
	./mvnw -q -DskipTests package

test:
	./mvnw -q test

run:
	./mvnw spring-boot:run

docker-up:
	docker compose up --build -d

docker-down:
	docker compose down -v

clean:
	./mvnw -q clean
