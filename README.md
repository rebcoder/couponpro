# CouponPro 🎟️

CouponPro is a **Spring Boot–based Coupon Management System** that supports multiple coupon types and strategies.  
It allows you to create, manage, and apply coupons (Cart-wise, Product-wise, and Buy X Get Y) to shopping carts in a clean and extensible way.

---

## ✨ Features
- **Coupon Types**
  - **Cart-wise** → Apply discount to the entire cart if threshold met.
  - **Product-wise** → Apply discount to specific products.
  - **BxGy (Buy X Get Y)** → Buy X quantity of products and get Y products free/discounted.
- **Coupon Strategies** → Follows **Strategy Design Pattern** for extensibility.
- **REST APIs** for creating, applying, and listing coupons.
- **DTO-based Request/Response** for clean API design.

---

## 📂 Project Structure
```

couponpro/
├── src/main/java/com/rebcoder/couponpro/
│   ├── controller/        # REST Controllers
│   ├── dto/               # Request/Response DTOs
│   ├── entity/            # Entities (Coupon, Cart, etc.)
│   ├── service/           # Services & Strategies
│   ├── strategy/          # CouponStrategy interfaces & implementations
│   └── CouponProApplication.java
├── src/test/java/...      # Unit & Integration Tests
├── pom.xml                # Maven Dependencies
└── README.md

````

---

## 🚀 Getting Started

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/rebcoder/couponpro.git
cd couponpro
````

### 2️⃣ Build & Run

```bash
mvn clean install
mvn spring-boot:run
```

The app will start at: `http://localhost:8080`

---

## 📌 API Examples

### Create Coupon

**POST** `/coupons`

```json
{
  "name": "Cart Discount 20%",
  "type": "CART_WISE",
  "repetitionLimit": 5,
  "expiresAt": "2026-01-01T05:29:59Z",
  "cartRule": {
    "threshold": 500.0,
    "discountPercent": 20.0
  }
}
```

### Find Applicable Coupons

**POST** `/coupons/applicable`

```json
{
  "items": [
    { "productId": 101, "price": 200, "quantity": 2 },
    { "productId": 102, "price": 150, "quantity": 1 }
  ]
}
```

**Response:**

```json
[
  {
    "id": 1,
    "name": "Cart Discount 20%",
    "type": "CART_WISE"
  },
  {
    "id": 2,
    "name": "Product Discount 10%",
    "type": "PRODUCT_WISE"
  }
]
```

### Apply Coupon

**POST** `/coupons/{couponId}/apply`

```json
{
  "items": [
    { "productId": 101, "price": 200, "quantity": 2 },
    { "productId": 102, "price": 150, "quantity": 1 }
  ]
}
```

---

## 🛠️ Tech Stack

* **Java 17+**
* **Spring Boot 3**
* **Maven**
* **PostgreSQL**
* **Lombok**
* **JUnit & Mockito**

---

## 🧩 Design Pattern Used

* **Strategy Pattern** → for applying different coupon types.
* **Service Layer** → for managing coupon logic.
* **DTOs** → for clean API interaction.

---

## 🧪 Testing

Run all unit tests:

```bash
mvn test
```

---


## 👨‍💻 Author

**Kartik B (Rebcoder)**

---

