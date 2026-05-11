# Dahab-Tech

A small backend-focused e-commerce demo built with Java Servlets, JSP, MySQL and Redis. The aim was to practice MVC, session and JWT authentication, filters, Redis caching, rate limiting, and a clean split between controllers, services, and DAOs. It is a course project, not production code.

## Stack

- Java 21
- Jakarta Servlet 6.0, JSP, JSTL 3.0 (Tomcat 10.1)
- MySQL 8
- Redis 7
- Maven

The UI is plain HTML rendered by JSPs. There is no CSS file, no JavaScript, and no client-side framework.

## What it does

- Catalog page that lists every product.
- Product details page with its own review feed. Reviews are tied to a product through a foreign key.
- Sign up, sign in, sign out, and delete account.
- Two authentication paths in parallel. After login the server creates an HttpSession and also issues a JWT cookie. `AuthFilter` accepts whichever the request carries, including an `Authorization: Bearer ...` header.
- Admin role. Only admin users can add or remove products. Regular users can post reviews on any product and delete their own reviews. They cannot delete other people's reviews, and admins cannot delete a user's review either.
- Redis cache on the product list, with a 60-second TTL that is invalidated when a product is added or removed.
- Redis-backed rate limiter on every authenticated request: 30 requests per 10 seconds per user.
- Server-side input validation in the service layer.
- Cascading deletes. Removing a product also wipes its reviews through `ON DELETE CASCADE`. Deleting an account wipes the user row and all reviews the user posted.
- Custom error and 404 pages wired up through `web.xml`.

## Project layout

```
src/main/java/com/saloom/task/
  controller/   Servlets (Login, Register, Logout, Home, ProductDetails,
                AddProduct, DeleteProduct, AddReview, DeleteReview,
                DeleteAccount)
  service/      Business logic (UserService, ProductService, ReviewService)
  dao/          JDBC access (UserDao, ProductDao, ReviewDao)
  model/        POJOs (User, Product, Review)
  util/         DBUtil, RedisUtil, JwtUtil, Validator, RateLimiter
  filter/       AuthFilter
  exception/    AppException

src/main/webapp/
  views/        Protected pages (home.jsp, product-details.jsp)
  login.jsp, register.jsp, error.jsp, 404.jsp, index.jsp
  WEB-INF/web.xml

database.sql    Schema and seed data
pom.xml
```

## Running it locally

1. Start MySQL and load the schema:

   ```
   mysql -u root -p < database.sql
   ```

   That creates the `products` database, the three tables (`users`, `product_cards`, `reviews`), and seeds two accounts and a few sample products. The seeded admin is `admin / admin123` and the seeded regular user is `user / user123`.

2. Start Redis on `localhost:6379`. If you use Docker:

   ```
   docker run -d -p 6379:6379 --name dahab-redis redis
   ```

3. If your MySQL credentials are not `root` / `mohamed999MB`, change them in `src/main/java/com/saloom/task/util/DBUtil.java`.

4. Build the WAR:

   ```
   ./mvnw clean package
   ```

   The output is `target/task-1.0-SNAPSHOT.war`.

5. Deploy on Tomcat 10.1 or newer. In IntelliJ, create a Tomcat run configuration pointing at the exploded artifact, then open `http://localhost:8080/task_war_exploded/home`.

## Caveats

- Passwords are stored in plain text. The JWT signing key is hard-coded in `JwtUtil.java`. Both were deliberate simplifications for the course project; do not reuse the code as it is in any real system.
- The reviews and rate limiter rely on MySQL and Redis being reachable. If either is down, requests fail with a 500 and the message is shown on `error.jsp`.
