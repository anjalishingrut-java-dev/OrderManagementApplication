# Product & Order Management System

## Objective

Backend application developed using Spring Boot for Product and Order Management.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Lombok

## Features

### ADMIN
- Add Product
- Update Product Price and Quantity
- Enable/Disable Product

### USER
- View Products
- Add To Cart
- Update Cart
- Remove Cart Items
- Place Order

---

## Additional Features

- DTO Validation
- Global Exception Handling
- Transaction Management
- Layered Architecture
- Inventory Validation

---

## Project Structure

controller
service
repository
entity
dto
exception


## Database Tables

- users
- products
- cart
- cart_items
- orders
- order_items

---

## Run Application

1. Create MySQL database

2. Update application.properties

3. Run project

## Sample APIs

## 1. Create Users

POST  
http://localhost:8080/users

Request:

```json
{
  "name":"Admin",
  "email":"admin@gmail.com",
  "password":"123",
  "role":"ADMIN"
}
```

```json
{
  "name":"Anjali",
  "email":"anjali@gmail.com",
  "password":"123",
  "role":"USER"
}
```

---

## 2. ADMIN Add Product

POST  
http://localhost:8080/admin/products

Request:

```json
{
  "name":"Laptop",
  "price":55000,
  "quantity":10
}
```

```json
{
  "name":"Mobile",
  "price":20000,
  "quantity":5
}
```

---

## 2. USER View Products

GET  
http://localhost:8080/admin/products

Expected Response:

```json
[
  {
    "id":1,
    "name":"Laptop",
    "price":55000,
    "quantity":10,
    "status":"ENABLED"
  }
]
```

---

## 3. ADMIN Update Product

PUT  
http://localhost:8080/admin/products/1

Request:

```json
{
  "name":"Laptop",
  "price":60000,
  "quantity":8
}
```

---

## 4. ADMIN Disable Product

PUT  
http://localhost:8080/admin/products/disable/1

Expected Response:

```json
{
  "status":"DISABLED"
}
```

---

## 5. USER Add To Cart

POST  
http://localhost:8080/cart

Request:

```json
{
  "userId":2,
  "productId":1,
  "quantity":2
}
```

Expected Response:

```text
Product added to cart
```

---

## 6. USER Update Cart Item

PUT  
http://localhost:8080/cart/1?quantity=3

Expected Response:

```text
Cart updated successfully
```

---

## 7. USER Remove Cart Item

DELETE  
http://localhost:8080/cart/1

Expected Response:

```text
Cart item removed
```

---

## 8. Add Again To Cart

POST  
http://localhost:8080/cart

Request:

```json
{
  "userId":2,
  "productId":1,
  "quantity":2
}
```

---

## 9. USER Place Order

POST  
http://localhost:8080/orders/2

Expected Response:

```text
Order placed successfully
```

---

## 10. Verify Inventory Reduced

GET  
http://localhost:8080/admin/products

Before Order:

```text
quantity = 10
```

After Order Of 2 Items:

```text
quantity = 8
```
