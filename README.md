# Windows CRM 🪟

CRM-система для компании по продаже и установке окон.

## О проекте
Система автоматизирует управление заказами, клиентами и складом оконной компании.

## Технологии
- Java 17
- Spring Boot 3.5
- Spring Data JPA / Hibernate
- PostgreSQL
- Swagger UI
- Spring Security
- JWT (JSON Web Token)
- Lombok

## Функциональность
- Управление клиентами (создание, поиск)
- Управление заказами (создание, смена статуса)
- Управление складом (материалы, остатки)

## Запуск проекта
1. Установи PostgreSQL
2. Создай базу данных `windows_crm`
3. Настрой `application.properties`
4. Запусти проект через IntelliJ IDEA

## Безопасность
- Регистрация и вход через `/api/auth/register` и `/api/auth/login`
- JWT токен выдаётся при успешном входе
- Все endpoints защищены — без токена возвращает 403
- Роли пользователей: ADMIN, MANAGER

## API документация
После запуска доступна по адресу:
http://localhost:8080/swagger-ui/index.html