
# Getting Started

### Technologies

The following technologies are used in this project:

* Spring Boot 3.2.5
* Gradle Kotlin
* Java 17
* Spring JPA ORM
* Lombok

### About

This project aims to create and list customers in a relational database.

The table structure is as follows:

| id |       cpf      |            name | holder |  segment | partnership |
| :- | :------------: | --------------: | -----: | -------: | ----------: |
| 1  | 111.111.111-11 | Michael Jackson |      s |   Retail |          EP |
| 2  | 222.222.222-22 |    Lebron James |      s | Uniclass |          OP |

### Post

| key          | value            |
| :----------- | :--------------- |
| Content-Type | application/json |

Request

**/api/v1/customer/:**

```
{
    "nome": "Maria dos Santos",
    "cpf": "113.123.127-54",
    "holder": true,
    "segment": "Uniclass",
    "partnership": "INSS"
}
```

#### GET

**/api/v1/customer/clientes:**

Response

```
{
    "id": 1,
    "nome": "Maria dos Santos",
    "cpf": "113.123.127-54",
    "holder": true,
    "segment": "Uniclass",
    "partnership": "INSS"
}
```

### Project Structure

The project is divided into three layers:

* adapter
* application
* domain

### To Run Locally

To run the project, you need to execute the command `docker compose up -d` in the terminal while in the project folder.
