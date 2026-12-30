# PharmaOS — B2B Pharmaceutical Trading & Supply Management Platform

**Java 21 · Spring Boot 4.1.2 · PostgreSQL · Kotlin · Jetpack Compose · REST APIs · Railway**

PharmaOS is a B2B pharmaceutical trading and supply management platform designed to connect pharmaceutical manufacturers, pharmaceutical brands, and stockists through a centralised digital system.

The platform supports pharmaceutical procurement workflows, including raw-material sourcing, medicine discovery, supplier comparison, inventory management, bulk ordering, order fulfilment, and returns management.

It consists of a native Android application and a Java-based Spring Boot backend, communicating through REST APIs.

---

## 1. Project Overview

PharmaOS models a pharmaceutical supply chain involving four user roles:

- **Manufacturer:** Registers and manages pharmaceutical raw materials, maintains batch-level inventory, and fulfils incoming procurement orders.
- **Brand / Pharmaceutical Company:** Manages branded formulations, product listings, inventory, raw-material procurement, and incoming orders.
- **Stockist / Distributor:** Discovers medicines, compares available branded products, places bulk orders, tracks fulfilment, and manages returns.
- **Administrator:** Handles account verification, approval, and supported administrative operations.

The platform is designed around the distinction between pharmaceutical product discovery and procurement. Stockists can explore medicines through generic composition, dosage form, and strength rather than relying exclusively on brand names.

---

## 2. Technology Stack

| Component | Technology |
|---|---|
| Android application | Native Android |
| Android language | Kotlin |
| UI framework | Jetpack Compose |
| Backend language | Java 21 |
| Backend framework | Spring Boot 4.1.2 |
| Persistence | Spring Data JPA / Hibernate |
| Database | PostgreSQL |
| Database logic | SQL, PL/pgSQL functions and triggers |
| API communication | REST APIs over HTTPS |
| Authentication | Spring Security, JWT |
| Version control | Git and GitHub |
| Backend deployment | Railway |
| Android development | Android Studio |

---

## 3. Repository Structure

The repository follows a monorepo structure containing both the Android application and backend.

```text
PharmaOS/
│
├── android-app/
│   └── Native Android application
│       ├── Kotlin
│       └── Jetpack Compose
│
├── backend/
│   └── Spring Boot backend
│       ├── Controllers
│       ├── Services
│       ├── Repositories
│       ├── Entities
│       ├── DTOs and Projections
│       ├── Configuration and Security
│       └── src/main/resources/
│           └── resourcefilesforsafebackup/
│               ├── New-pharmaos_backup_db_dump2.sql
│               ├── pharmaos_backup_db_dump.sql
│               └── LocalPostgrSQLDBConnection - pharmaos - public.png
│
├── docs/
│   └── manual-testing/
│       ├── Readme.md
│       ├── 01-Production Environment Connectivity/
│       ├── 02-Manufacturer Registration and Activation/
│       ├── 03-Manufacturer Raw Material Inventory Management/
│       ├── 04-Brand Registration and Offer Exploration/
│       ├── 05-Brand Product and Batch Management/
│       ├── 06-Brand Raw Material Procurement/
│       ├── 07-Stockist Registration and Medicine Discovery/
│       ├── 08-Stockist Order Placement and History/
│       ├── 09-Brand Registration and Product Listing/
│       ├── 10-Stockist Multi-Seller Order Placement and History/
│       ├── 11-Brand Seller Order Fulfilment/
│       └── 12-Stockist Return Request Management/
│
├── README.md
└── .gitignore
```

---

## 4. Core Functional Modules

### User Management and Authentication

- Role-based registration and login.
- Administrator-controlled account approval.
- Account verification and status tracking.
- JWT-based authentication.
- Access-token and refresh-token handling, including refresh-token rotation.

### Product and Medicine Discovery

- Manufacturer raw-material catalogue management.
- Brand-specific pharmaceutical product listings.
- Generic medicine discovery through composition, dosage form, and strength.
- Exploration and comparison of available branded offers.

### Procurement and Checkout

- Raw-material procurement by pharmaceutical brands.
- Stockist purchasing of branded pharmaceutical products.
- Grouped checkout supporting multiple sellers.
- Backend-side product-price retrieval and financial validation.
- Seller-specific order packages generated from a single checkout.

### Inventory and Batch Management

- Product batch registration and management.
- Expiry-date tracking.
- Batch-level stock reservation.
- FEFO (First Expiry, First Out) allocation strategy.
- Protection against reserving stock that is already allocated to active orders.

### Order Fulfilment and Returns

- Seller-specific order processing.
- Independent fulfilment status for each seller package.
- Buyer-side order history.
- Return requests associated with eligible delivered packages.
- Separate order and return lifecycle tracking.

---

## 5. Backend Architecture

The backend follows a layered architecture built around Spring Boot and Spring Data JPA.

```text
             Android Application
              Kotlin + Compose
                     |
                     | HTTPS / REST
                     |
                     v
              REST Controllers
                     |
                     v
               Service Layer
                     |
              Business Logic
                     |
                     v
             Repository Layer
                     |
                 JPA / ORM
                     |
                     v
                PostgreSQL
             /       |       \
         Tables   Functions  Triggers
```

The backend separates HTTP request handling, business logic, persistence operations, and database-side responsibilities.

JPA entities represent persistent domain objects, repositories handle data access, and DTOs and projections support API request and response structures.

### Database-Level Business Logic

The PostgreSQL database is not used only as a passive storage layer. Selected business operations are supported by database-side logic implemented through PL/pgSQL functions and triggers.

The schema incorporates relationships, constraints, custom database types, and triggers for coordinating relevant data transitions.
![PostgrSQL Database Architecture](/backend/src/main/resources/resourcefilesforsafebackup/LocalPostgrSQLDBConnection%20-%20pharmaos%20-%20public.png)

### Inventory Reservation

The backend implements batch-level stock reservation using FEFO allocation.

The reservation workflow:

1. Retrieves eligible batches in FEFO order.
2. Locks the relevant batch rows using pessimistic write locking.
3. Determines the active reserved quantity for each batch.
4. Calculates the net available quantity.
5. Allocates stock across batches until the requested quantity is fulfilled.
6. Rejects the reservation if sufficient stock cannot be allocated.

This approach is intended to coordinate competing procurement requests against available batch inventory.

### Multi-Seller Checkout

A single buyer checkout can contain products from multiple sellers.

The backend creates a parent checkout and separate seller-specific order packages. Each package maintains its own seller association, order information, and fulfilment status.

This allows sellers to process their respective packages independently instead of treating the entire checkout as one indivisible fulfilment operation.

---

## 6. System Environments

The Android application supports three environments:

| Environment | Purpose |
|---|---|
| DEMO | Local seeded demonstration data |
| DEV LIVE | Communication with a locally running backend |
| PROD LIVE | Communication with the deployed Railway backend |

The environment can be selected through the application settings.

The Android application communicates with the selected backend environment through REST APIs. It does not connect directly to PostgreSQL.

---

## 7. Running the Backend Locally

### Prerequisites

- Java 21
- PostgreSQL
- Git

### Clone the repository

```bash
git clone https://github.com/jayadithyapraneeth/PharmaOS.git
cd PharmaOS
```

### Restore the PostgreSQL database

The repository contains SQL database backups under:

```text
backend/src/main/resources/resourcefilesforsafebackup/
```

For a fresh local setup, use the newer schema backup:

```text
New-pharmaos_backup_db_dump2.sql
```

The older `pharmaos_backup_db_dump.sql` is retained as an earlier database backup and should not be used as a substitute for the newer schema.

Create a local PostgreSQL database:

```bash
createdb pharmaos_dev
```

Alternatively, create a database named `pharmaos_dev` through pgAdmin.

From the repository root, restore the schema and database contents:

```bash
psql -v ON_ERROR_STOP=1 \
  -d pharmaos_dev \
  -f backend/src/main/resources/resourcefilesforsafebackup/New-pharmaos_backup_db_dump2.sql
```

On Windows PowerShell, the equivalent command is:

```powershell
psql -v ON_ERROR_STOP=1 -d pharmaos_dev -f "backend/src/main/resources/resourcefilesforsafebackup/New-pharmaos_backup_db_dump2.sql"
```

Ensure that PostgreSQL is running and that the database user has the required permissions to create the database objects.

### Configure database connection

Navigate to the backend directory:

```bash
cd backend
```

Configure the following environment variables using your local PostgreSQL credentials:

```text
PHARMAOS_DB_URL
PHARMAOS_DB_USERNAME
PHARMAOS_DB_PASSWORD
```

For example, the database URL should point to your local database:

```text
PHARMAOS_DB_URL=jdbc:postgresql://localhost:5432/pharmaos_dev
```

Keep database credentials outside the repository.

### Start the backend

Linux / macOS:

```bash
./mvnw spring-boot:run
```

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The backend uses port `8080` by default, unless overridden through the `PORT` environment variable.

---

## 8. Running the Android Application

### Prerequisites

- Android Studio
- Android SDK compatible with the project configuration
- Android emulator or physical Android device

### Steps

1. Clone the repository.
2. Open the `android-app` directory in Android Studio.
3. Allow Gradle synchronisation to complete.
4. Connect an emulator or physical Android device.
5. Select the required environment in application settings.
6. Build and run the application.

For production-backend evaluation, select **PROD LIVE**.

---

## 9. Backend Deployment

The Spring Boot backend is deployed on Railway.

The GitHub monorepo is connected to Railway, with the backend directory configured as the deployment root.

| Railway setting | Configuration |
|---|---|
| Root Directory | `/backend` |
| Build Command | `sh ./mvnw clean package -DskipTests` |
| Start Command | `java -jar target/*.jar` |

The deployed backend is accessible at:

**Production backend:**  
https://pharmaosbackend-production.up.railway.app/

PostgreSQL connection settings are maintained through Railway environment variables.

---

## 10. Manual Testing and Verification

The application was manually tested through **12 sequential testing stages**, with **184 screenshots** collected as supporting evidence.

The testing process covers the application journey across Manufacturer, Brand, Stockist, and Administrator roles.

### Testing Scope

- Connectivity verification across DEMO, DEV LIVE, and PROD LIVE environments.
- User registration, account verification, and administrator approval.
- Manufacturer raw-material and batch management.
- Brand product registration and inventory management.
- Raw-material procurement and financial validation.
- Generic medicine discovery and branded offer comparison.
- Stockist checkout and order-history verification.
- Multi-seller checkout and seller-specific order packages.
- Independent seller-side order fulfilment.
- Return submission and return-status management.

The testing documentation and screenshot evidence are maintained under:

```text
docs/manual-testing/Readme.md
```

The documented business workflows were tested using the DEVELOPMENT database. Consequently, the records visible in the testing evidence should not be expected to exist in the PRODUCTION database.

The testing documentation distinguishes intended test objectives from verified outcomes. Database records were examined against the operations performed during the documented workflows.

---

## 11. Scope and Implementation Notes

PharmaOS includes a number of advanced concepts in its project design and supporting documentation. Their implementation status should be distinguished from the functional modules described above.

Some areas remain incomplete or require further development:

- Actual logistics-cost calculation and collection are not implemented as a complete workflow. Logistics values may be supplied in checkout requests, but the platform does not yet provide a complete logistics pricing and collection mechanism.
- Advanced proposed features such as the Best-Buy Basket Optimizer, Pharma Trust Score, and Supply Shortage Early-Warning System are not presented as completed capabilities.
- Additional backend and application features identified in the API contract and backend gap register remain subject to future implementation.

The repository's API contract and backend gap register provide further details about the current integration status and outstanding work.

---

## 12. Security and Configuration

- Backend APIs use Spring Security and JWT-based authentication.
- Passwords are encoded using BCrypt.
- Refresh tokens are stored as hashes and rotated during renewal.
- Role-based access restrictions are applied to protected API routes.
- Database credentials and deployment secrets should be maintained outside source control.
- Production configuration is managed through environment variables.

---

## 13. Project Links

**Main repository:**  
https://github.com/jayadithyapraneeth/PharmaOS

**Production backend:**  
https://pharmaosbackend-production.up.railway.app/

---

## 14. Project Information

| Attribute | Details |
|---|---|
| Project | PharmaOS |
| Domain | B2B Pharmaceutical Trading and Supply Management |
| Android application | Kotlin, Jetpack Compose |
| Backend | Java 21, Spring Boot 4.1.2 |
| Persistence | Spring Data JPA / Hibernate |
| Database | PostgreSQL |
| Deployment | Railway |
| Version control | Git and GitHub |
