PRODUCT MANAGEMENT SYSTEM - SPRING BOOT REST API

This starter project follows the Product Management System REST API section
of your college specification. It implements the backend only; the supplied
specification does not define a frontend.

REQUIREMENTS
- Java 21
- Eclipse IDE with Maven support
- MySQL Server 8

BEFORE RUNNING
1. Open src/main/resources/application.properties.
2. Replace CHANGE_ME with the MySQL root password you created.
3. Confirm the database exists in MySQL:
      CREATE DATABASE product_management;
4. In Eclipse, choose File > Import > Maven > Existing Maven Projects.
5. Browse to the extracted ProductManagement folder and click Finish.
6. Wait for Maven dependencies to download.
7. Right-click ProductManagementApplication.java > Run As > Java Application
   (or Spring Boot App if that option is available).

The application uses Hibernate ddl-auto=update to create the Products table
from the Product entity. Do not create a different table manually.

API ENDPOINTS
POST   /api/v1/products
GET    /api/v1/products
GET    /api/v1/products/{productId}
PUT    /api/v1/products/{productId}
DELETE /api/v1/products/{productId}
GET    /api/v1/products/reports/price?minPrice=100
GET    /api/v1/products/reports/category?category=Electronics
GET    /api/v1/products/reports/top-stock?limit=5

EXAMPLE POST/PUT JSON
{
  "productName": "Wireless Mouse",
  "category": "Electronics",
  "price": 599.00,
  "quantity": 20
}

NOTES
- Price must be greater than 0.00; quantity must be 0 or greater.
- The response includes a derived lowStock boolean. The starter threshold is
  quantity <= 5; change LOW_STOCK_THRESHOLD in ProductServiceImpl if your
  instructor specifies a different threshold.
- The specification describes findTopNByOrderByQuantityDesc(Pageable).
  Spring Data uses Pageable to supply the dynamic N limit; this project
  implements that behavior with findByOrderByQuantityDesc(Pageable).
- This is a backend REST API project. No frontend is included because the
  provided project specification does not describe one.
