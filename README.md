# PharmaOS
### B2B Pharmaceutical Trading and Supply Management System

PharmaOS is a B2B pharmaceutical trading and supply management platform designed to connect pharmaceutical manufacturers, pharmaceutical companies/brands, and stockists/distributors through a centralised digital platform.

It aims to simplify pharmaceutical procurement through structured product discovery, supplier comparison, bulk ordering, order tracking, batch management, and returns management.

---

## 1. Project Overview

PharmaOS provides role-based functionality for four types of users:

- **Manufacturer:** Registers manufactured products, manages product availability, and fulfils incoming orders.
- **Brand / Pharmaceutical Company:** Manages branded formulation details, product listings, inventory, and incoming orders.
- **Stockist / Distributor:** Explores medicines, compares suppliers, places bulk orders, tracks fulfilment, and manages relevant stock and returns.
- **Administrator:** Manages user verification and supported administrative operations.

The Android application communicates with the backend through REST APIs. The backend processes business logic and interacts with the PostgreSQL database.

## 2. Technology Stack

| Component | Technology |
|---|---|
| Android application | Native Android |
| Programming language | Kotlin |
| UI framework | Jetpack Compose |
| Backend | Java, Spring Boot |
| Database | PostgreSQL |
| API communication | REST APIs over HTTPS |
| Version control | Git and GitHub |
| Backend deployment | Railway |
| Android development environment | Android Studio |

## 3. Repository Structure

This repository contains both applications in a monorepo structure.

```text
PharmaOS/
│
├── android-app/
│   └── Android frontend application
│
├── backend/
│   └── Spring Boot backend application
│
├── docs/
│   └── manual-testing/
│       ├── README.md
│       ├── 01-Production Environment Connectivity/
│       ├── 02-Manufacturer Registration and Activation/
│       ├── 03-Manufacturer-Raw Material Inventory Management/
│       ├── 04-BrandA- Registration and offer exploration/
│       ├── 05-BrandA-Product and Batch Management/
│       ├── 06-BrandA-Raw Material Procurement/
│       ├── 07-Stockist Registration and Medicine Discovery/
│       ├── 08-Stockist-Order Placement and History - GST&Logistics_NOT ADDED/
│       ├── 09-BrandB- Registration and Product Listing/
│       ├── 10-Stockist-Multi-Seller-Order Placement and History/
│       └── 11-Brand-Seller-Order fullfilment/
│       └── 12-Stockist-Return Request Management/
│
├── README.md
└── .gitignore
```

## 4. Main Functional Modules

The project covers the following functional areas:

1. User registration, login, and account verification.
2. Role-based dashboards and access.
3. Pharmaceutical product catalogue management.
4. Medicine and raw-material exploration.
5. Supplier and product offer comparison.
6. Smart basket and bulk checkout.
7. Seller-specific order management and fulfilment tracking.
8. Batch and expiry management.
9. Stock reservation and inventory management.
10. Return request and return processing.
11. Relevant transaction and procurement information.

The project report also describes proposed advanced features, including the Best-Buy Basket Optimizer, Pharma Trust Score, and Supply Shortage Early-Warning System. Their implementation status should be evaluated separately from the currently verified modules.

## 5. System Architecture

```text
       Android Application
       Kotlin + Jetpack Compose
                |
                | HTTPS / REST APIs
                |
                v
       Spring Boot Backend
          Java 21
                |
                | Database Access
                |
                v
          PostgreSQL
```

The Android application does not connect directly to PostgreSQL. All database operations are handled by the Spring Boot backend.

## 6. Running the Backend Locally

### Prerequisites

- Java 21
- PostgreSQL
- Git

### Steps

Clone the repository:

```bash
git clone https://github.com/jayadithyapraneeth/PharmaOS.git
cd PharmaOS
```

Navigate to the backend directory:

```bash
cd backend
```

Configure the required database environment variables using your local PostgreSQL configuration. Do not commit database passwords or credentials to GitHub.

The backend uses the following environment variable names:

```text
PHARMAOS_DB_URL
PHARMAOS_DB_USERNAME
PHARMAOS_DB_PASSWORD
```

Run the backend:

```bash
./mvnw spring-boot:run
```

On Windows, the Maven wrapper can also be invoked with:

```powershell
.\mvnw.cmd spring-boot:run
```

The backend's default local port is configured by the Spring Boot application configuration.

## 7. Running the Android Application

### Prerequisites

- Android Studio
- Android SDK compatible with the project configuration
- A compatible Android emulator or physical Android device

### Steps

1. Clone the repository.
2. Open the `android-app` directory in Android Studio.
3. Allow Gradle synchronisation to complete.
4. Connect an emulator or physical Android device.
5. Select the required application environment in Settings.
6. Build and run the application.

### Application Environments

The application supports three environments:

- **DEMO:** Uses local seeded demonstration data.
- **DEV LIVE:** Connects to a locally running Spring Boot backend.
- **PROD LIVE:** Connects to the deployed Railway backend.

For production evaluation, select PROD LIVE.

## 8. Production Backend Deployment

The Spring Boot backend is deployed using Railway.

The monorepo is connected to GitHub, and Railway is configured to deploy only the backend directory.

| Railway setting | Configuration |
|---|---|
| Root Directory | `/backend` |
| Build Command | `sh ./mvnw clean package -DskipTests` |
| Start Command | `java -jar target/*.jar` |

The backend's public base URL is:

```text
https://pharmaosbackend-production.up.railway.app/
```

The PostgreSQL connection settings are maintained through Railway environment variables. Sensitive credentials must not be committed to the repository.

## 9. Manual Testing and Verification

Manual testing was conducted across 12 stages, with 184 screenshots collected as supporting evidence.

The testing documentation and screenshots are organised under:

`docs/manual-testing/`

Each workflow directory contains its corresponding screenshots.

The evidence is intended to demonstrate the application screens, user interactions, workflow progression, and observed results.

**Testing environment:** The manual testing workflows were conducted on the DEVELOPMENT database and therefore the data interpreted in the testing evidence will not be present in the PRODUCTION enviroment.

Refer to [`docs/manual-testing/README.md`](docs/manual-testing/README.md) for the proper understanding of the testing workflow.

## 10. Database

PharmaOS uses PostgreSQL to store application information, including:

- User accounts and roles.
- Manufacturer and brand product details.
- Product batches and inventory.
- Checkout and seller-specific order packages.
- Stock reservations.
- Return requests.

The database schema and backend data-access logic are maintained separately from the Android application.

## 11. Security and Configuration

- Database credentials and other secrets must be maintained outside the source repository.
- Backend APIs enforce role-based access.
- Android communicates with the backend through REST APIs.
- Production configuration is maintained using Railway environment variables.
- Never commit passwords, access tokens, private keys, or production database credentials.

## 12. Project Repository

**GitHub:**  
https://github.com/jayadithyapraneeth/PharmaOS

**Production backend:**  
https://pharmaosbackend-production.up.railway.app/

---

## 13. Project Information

**Project Name:** PharmaOS  
**Project Type:** B2B Pharmaceutical Trading and Supply Management System  
**Frontend:** Kotlin and Jetpack Compose  
**Backend:** Java and Spring Boot  
**Database:** PostgreSQL  
**Deployment Platform:** Railway  
**Version Control:** GitHub
