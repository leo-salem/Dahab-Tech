E-Commerce Web Application

(Backend-Focused)

Project Description
This project focuses on designing and implementing a structured backend system
for a web application using Java-based technologies.
You are expected to build a simple e-commerce platform that demonstrates solid
understanding of backend architecture, request handling, authentication
mechanisms, and data management. The system should follow a clear MVC-based
structure and apply best practices in organizing code and separating concerns.
The application must support user authentication, product management, and data
persistence, while ensuring efficient performance through caching and controlled
access using rate limiting. Both session-based and token-based approaches should
be used to reflect different authentication strategies.
The goal is to produce a clean, well-structured backend that is maintainable,
scalable in design, and demonstrates practical understanding of the concepts
covered during the course.
Requirements Checklist

Point Explanation Done?

Home page that displays o All products○

o Logged-in user information○
o Review/feedback section

Proper use of o Servlets
o Helper classes
o POJO classes
o Filters

AuthFilter
implementation

o Intercepts and validates incoming
requests
o Protects secured endpoints
Database integration o Store Users, Products, and Reviews

o Use a relational database (e.g.,
MySQL)

Caching using Redis o Improve performance of product

retrieval
o Local Redis or Redis Cloud
Authentication system o Sign Up and Sign In pages
o Sessions (stateful)
o JWT (stateless)
o Proper token creation and validation

User actions o Sign out
o Delete account
Product management o Add new products
o Delete products
Rate Limiting o Implement using Redis
o Limit repeated requests
Error Handling o Handle exceptions properly
o Return meaningful error messages
o Avoid exposing internal details
Code Quality o Clean and readable code
o Meaningful naming
o Proper comments
o Basic logging

Bonus Points
• Add Product Details Page (view full product information)
• Implement Admin Privileges:
○ Only admin can add or delete products
• Separate layers clearly:
○ Controller (Servlet)
○ Service (business logic)
○ DAO (database access)
• Advanced error handling (custom pages or centralized handling)
• Server-side input validation

