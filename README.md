# Sakila Film API

A modern Quarkus 3.x REST API for the MySQL Sakila sample database. Features pagination, actor relationships, and bulk updates using Hibernate ORM Panache.

**Tech Stack:** Quarkus 3.33.1, Hibernate ORM Panache, RESTEasy Reactive, MySQL, JUnit 5

If you want to learn more about Quarkus, please visit its website: <https://quarkus.io/>.

# Database
Install the Sakila sample database. To download and run it as a Docker container on port 3306, run:

```shell script
 docker run -d --publish 3306:3306 --name mysqld restsql/mysql-sakila
```

## Running the application in dev mode

You can run your application in dev mode that enables live coding using:

```shell script
./mvnw quarkus:dev
```

> **_NOTE:_**  Quarkus now ships with a Dev UI, which is available in dev mode only at <http://localhost:8080/q/dev/>.

## Packaging and running the application

The application can be packaged using:

```shell script
./mvnw package
```

It produces the `quarkus-run.jar` file in the `target/quarkus-app/` directory.
Be aware that it’s not an _über-jar_ as the dependencies are copied into the `target/quarkus-app/lib/` directory.

The application is now runnable using `java -jar target/quarkus-app/quarkus-run.jar`.

If you want to build an _über-jar_, execute the following command:

```shell script
./mvnw package -Dquarkus.package.jar.type=uber-jar
```

The application, packaged as an _über-jar_, is now runnable using `java -jar target/*-runner.jar`.

## Creating a native executable

You can create a native executable using:

```shell script
./mvnw package -Dnative
```

Or, if you don't have GraalVM installed, you can run the native executable build in a container using:

```shell script
./mvnw package -Dnative -Dquarkus.native.container-build=true
```

You can then execute your native executable with: `./target/quarkus-1.0.0-SNAPSHOT-runner`

If you want to learn more about building native executables, please consult <https://quarkus.io/guides/maven-tooling>.

## API Endpoints

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/film/{id}` | GET | Get film by ID (returns title or "No film was found!") |
| `/pagedFilms/{page}/{minLength}` | GET | Paginated films longer than minLength, sorted by length |
| `/actors/{startsWith}/{minLength}` | GET | Films with actors, filtered by title prefix and length |
| `/update/{minLength}/{rentalRate}` | GET | Bulk update rental rate for films longer than minLength |

**Examples:**
```bash
# Get film by ID
curl http://localhost:8080/film/1

# Get page 1 of films longer than 120 minutes
curl http://localhost:8080/pagedFilms/1/120

# Get films starting with "A", longer than 100 min with actors
curl http://localhost:8080/actors/A/100

# Update rental rate to $5.99 for films longer than 180 min
curl http://localhost:8080/update/180/5.99
```

## Running Tests

```bash
./mvnw test
```

17 integration tests verify repository and controller functionality.

## Related Guides

- [Hibernate ORM with Panache](https://quarkus.io/guides/hibernate-orm-panache) - Simplified data access
- [Quarkus REST](https://quarkus.io/guides/rest) - Building REST APIs
- [Sakila Database](https://dev.mysql.com/doc/sakila/en/) - MySQL sample database
