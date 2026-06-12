# Employee API test assignment

Тестовое задание на Spring Boot 3 и Java 17.

## Задание

Создать API для работы с сотрудником.

Необходимо реализовать возможность:

- добавить нового сотрудника;
- изменить зарплату сотрудника;
- изменить паспортные данные сотрудника;
- получить сотрудника по id.

Response карточки сотрудника должен содержать поля:

- `name`
- `surname`
- `passportNumber`
- `passportDate`
- `salary`

## Архитектурное примечание

Изменение зарплаты и изменение паспортных данных могут выполняться разными отделами, поэтому ответственность разделена:

- `EmployeeService` отвечает за создание и получение сотрудника;
- `PayrollService` отвечает за изменение зарплаты;
- `PassportService` отвечает за изменение паспортных данных.

## API

### Добавить сотрудника

```http
POST /api/employees
Content-Type: application/json
```

```json
{
  "name": "Ivan",
  "surname": "Petrov",
  "passportNumber": "AB1234567",
  "passportDate": "2020-01-15",
  "salary": 120000
}
```

### Получить сотрудника по id

```http
GET /api/employees/{id}
```

### Изменить зарплату

```http
PATCH /api/employees/{id}/salary
Content-Type: application/json
```

```json
{
  "salary": 150000
}
```

### Изменить паспортные данные

```http
PATCH /api/employees/{id}/passport
Content-Type: application/json
```

```json
{
  "passportNumber": "CD7654321",
  "passportDate": "2024-03-20"
}
```

## Что реализовано

- REST API;
- in-memory хранилище;
- аспект логирования для controller/service слоев;
- глобальная обработка ошибок;
- валидация входных запросов;
- тесты, часть из которых проходит, а часть намеренно падает.

## Запуск

```bash
mvn spring-boot:run
```

## Тесты

```bash
mvn test
```

В проекте специально есть тесты с неверными ожиданиями:

- `EmployeeControllerIntentionalFailureTest`;
- один тест в `PayrollServiceTest`.

Это сделано по условию задания: часть тестов должна проходить, а часть нет.
