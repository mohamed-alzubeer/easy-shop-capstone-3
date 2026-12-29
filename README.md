# EasyShop – Capstone 3

## Project Description

EasyShop is a full-stack e-commerce application built with Java and Spring Boot. It allows customers to browse products, search and filter products, manage shopping carts, update their profiles, and complete purchases.

This project was developed as part of the Year Up United / Pluralsight Java Application Development program.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Spring Security
- REST APIs
- Maven
- Git and GitHub
- Insomnia
- IntelliJ IDEA

## Completed Project Phases

### Phase 1: CategoriesController
- Retrieve all product categories.
- Retrieve a category by ID.
- Retrieve products by category.
- Create, update, and delete categories.
- Restrict category modifications to administrators.

### Phase 2: Fix Bugs
- Fixed product search functionality.
- Corrected product filtering.
- Fixed product stock updates.

### Phase 3: Shopping Cart
- Retrieve the customer's shopping cart.
- Add products to the cart.
- Update product quantities.
- Remove all items from the cart.
- Calculate cart totals.

### Phase 4: User Profile
- Retrieve customer profile information.
- Update customer profile information.
- Connect profile information to the authenticated user.

### Phase 5: Checkout
- Create customer orders.
- Save purchased products as order line items.
- Store shipping information.
- Calculate and save order details.
- Clear the shopping cart after successful checkout.

## Main API Endpoints

| HTTP Method | Endpoint | Description |

| GET | `/categories` | Retrieve all categories |
| GET | `/categories/{id}` | Retrieve a category |
| GET | `/categories/{categoryId}/products` | Retrieve products by category |
| POST | `/categories` | Create a category |
| PUT | `/categories/{id}` | Update a category |
| DELETE | `/categories/{id}` | Delete a category |
| GET | `/cart` | Retrieve shopping cart |
| POST | `/cart/products/{productId}` | Add a product to cart |
| PUT | `/cart/products/{productId}` | Update cart quantity |
| DELETE | `/cart` | Clear shopping cart |
| GET | `/profile` | Retrieve customer profile |
| PUT | `/profile` | Update customer profile |
| POST | `/orders` | Complete checkout |

## Installation and Setup

### Prerequisites

Make sure you have installed:

- Java 17 or later
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Maven

### Steps

1. Clone the repository:

   
   git clone https://github.com/mohamed-alzubeer/easy-shop-capstone-3.git
   

2. Open the project in IntelliJ IDEA.

3. Configure your MySQL database connection in `application.properties`.

4. Make sure your MySQL database is running.

5. Build and run the Spring Boot application.

6. Use Insomnia or another API testing tool to test the endpoints.

## Testing

The application was tested using Insomnia.

The following functionality was verified:

- Category operations.
- Product search and filtering.
- Product stock updates.
- Shopping cart operations.
- Customer profile operations.
- Order creation and checkout.
- Saving order line items in MySQL.
- Clearing the shopping cart after checkout.

## Author

Mohamed Bilal

Java Application Development  
Year Up United / Pluralsight

