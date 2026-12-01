# Інформаційна система управління гуртожитком (DormManager)

Вебзастосунок для автоматизації обліку мешканців, управління житловим фондом, поселення/виселення студентів, обробки заявок на ремонт (Helpdesk) та інформування мешканців студентського гуртожитку.

**Автор:** Травінський С.А., група ІПЗ-43  
**Університет:** Карпатський національний університет імені В. Стефаника  
**Дисципліна:** Професійна практика програмної інженерії (Тема № 9)

---

## Стек технологій

* **Frontend:** Angular 18 (Standalone Components, Signals, Reactive Forms), TypeScript, Tailwind CSS, Vite/esbuild
* **Backend:** Java 21, Spring Boot 3.3, Spring Web MVC, Spring Security (JWT + BCrypt), Spring Data JPA (Hibernate)
* **Database:** PostgreSQL 16
* **API Docs & Testing:** OpenAPI / Swagger UI, JUnit 5, Mockito, Postman

---

## Структура проєкту

```text
dormitory-management-system/
├── backend/              # Серверна частина (Spring Boot REST API)
├── frontend/             # Клієнтська частина (Angular 18 SPA)
├── database/             # SQL-скрипти створення (schema.sql) та наповнення (seed_data.sql) БД
├── postman/              # Колекція Postman для тестування REST API
└── docker-compose.yml    # Швидкий запуск PostgreSQL у Docker
```

---

## Швидкий старт

### 1. Запуск бази даних PostgreSQL
За допомогою Docker:
```bash
docker-compose up -d
```
Скрипти `database/schema.sql` та `database/seed_data.sql` виконаються автоматично під час першого запуску контейнера.

### 2. Запуск Backend (Spring Boot)
```bash
cd backend
mvn spring-boot:run
```
API буде доступне за адресою `http://localhost:8080/api`, а Swagger UI — за адресою `http://localhost:8080/swagger-ui.html`.

Запуск модульних тестів:
```bash
mvn test
```

### 3. Запуск Frontend (Angular)
```bash
cd frontend
npm install
npm start
```
Інтерфейс відкриється за адресою `http://localhost:4200`.

---

## Основні REST API ендпоінти

| Метод | Ендпоінт | Ролі | Опис |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/login` | Усі | Автентифікація та отримання JWT |
| `POST` | `/api/auth/register` | Усі | Реєстрація нового користувача |
| `GET` | `/api/rooms` | Admin, Student | Список усіх кімнат |
| `POST` | `/api/rooms` | Admin | Додавання нової кімнати |
| `DELETE` | `/api/rooms/{id}` | Admin | Видалення кімнати |
| `POST` | `/api/residents/check-in` | Admin | Поселення студента з перевіркою місць |
| `POST` | `/api/residents/check-out/{residencyId}` | Admin | Виселення студента |
| `GET` | `/api/tickets` | Усі | Список заявок на ремонт |
| `POST` | `/api/tickets` | Student | Створення заявки на ремонт |
| `PATCH` | `/api/tickets/{id}/status` | Admin, Technician | Оновлення статусу заявки |
| `GET / POST` | `/api/announcements` | Усі / Admin | Перегляд та публікація оголошень |
