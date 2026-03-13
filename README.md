# Vehicle Insurance Management System

A comprehensive RESTful API system for managing vehicle insurance operations, built with Spring Boot and PostgreSQL.

## 📋 Table of Contents
- [Project Overview](#project-overview)
- [Technology Stack](#technology-stack)
- [Database Schema](#database-schema)
- [API Endpoints](#api-endpoints)
- [Postman Testing](#postman-testing)
- [Setup Instructions](#setup-instructions)

## 🎯 Project Overview

The Vehicle Insurance Management System is a backend application that manages the complete lifecycle of vehicle insurance operations, including:
- Customer registration and management
- Vehicle registration
- Insurance policy creation and tracking
- Claims processing
- Agent and investigator assignment
- Location-based hierarchical data (Province → District → Sector → Cell → Village)

## 🛠 Technology Stack

- **Framework**: Spring Boot 3.4.1
- **Language**: Java 21
- **Database**: PostgreSQL
- **ORM**: Spring Data JPA (Hibernate)
- **Build Tool**: Maven
- **API Testing**: Postman

## 📊 Database Schema

The system implements a relational database with the following entities:

![Entity Relationship Diagram](vehicle%20insurance%20management%20system%20screenshots/0.%20Entity%20Relation%20diagram%20of%20vehicle%20insurance%20management%20system.png)

### Core Entities:
- **Customer**: Stores customer information with location reference
- **Vehicle**: Vehicle details linked to customers
- **Policy**: Insurance policies linking customers and vehicles
- **Claim**: Insurance claims filed against policies
- **Agent**: Insurance agents managing policies
- **ClaimInvestigator**: Investigators assigned to claims
- **Location**: Hierarchical location data (Province → Village)

## 🔌 API Endpoints

### Customer Management
- `POST /api/customers/save?villageId={id}` - Register new customer
- `GET /api/customers/all` - Retrieve all customers
- `GET /api/customers/byProvince?provinceCode={code}&provinceName={name}` - Get customers by province

### Vehicle Management
- `POST /api/vehicles/save?customerId={id}` - Register vehicle to customer
- `GET /api/vehicles/all` - Retrieve all vehicles
- `GET /api/vehicles/byCustomer?customerId={id}` - Get vehicles by customer

### Policy Management
- `POST /api/policies/save?customerId={id}&vehicleId={id}` - Create insurance policy
- `GET /api/policies/all?page={n}&size={n}&sortField={field}&direction={asc|desc}` - Get all policies (paginated)
- `GET /api/policies/byCustomer?customerId={id}` - Get policies by customer

### Claim Management
- `POST /api/claims/save?policyId={id}` - File insurance claim
- `GET /api/claims/all` - Retrieve all claims

### Location Management
- `POST /api/locations/save?parentId={id}` - Add location (hierarchical)
- `GET /api/locations/all` - Get all locations
- `GET /api/locations/province?codeOrName={value}` - Find province by code or name

### Agent Management
- `POST /api/agents/save` - Register insurance agent
- `GET /api/agents/all` - Get all agents

### Investigator Management
- `POST /api/investigators/save?claimId={id}` - Assign investigator to claim
- `GET /api/investigators/byClaim?claimId={id}` - Get investigator by claim

## 🧪 Postman Testing

The API was thoroughly tested using Postman. Below are the test scenarios with corresponding screenshots:

### 1. Customer Registration
**Endpoint**: `POST /api/customers/save?villageId={villageId}`

![Customer Registration](vehicle%20insurance%20management%20system%20screenshots/1.%20saving%20the%20customer%20details%20.png)

**Test Case**: Successfully registered a customer with personal details including name, email, phone number, national ID, date of birth, gender, and village location reference.

**Expected Result**: HTTP 201 Created with success message
**Actual Result**: ✅ Customer saved successfully

---

### 2. Retrieve All Customers
**Endpoint**: `GET /api/customers/all`

![Get All Customers](vehicle%20insurance%20management%20system%20screenshots/2.%20Retrieving%20all%20customers%20in%20the%20database.png)

**Test Case**: Retrieved all registered customers from the database with their complete information including nested location data.

**Expected Result**: HTTP 200 OK with array of customer objects
**Actual Result**: ✅ Successfully retrieved all customers with hierarchical location data

---

### 3. Location (Province) Registration
**Endpoint**: `POST /api/locations/save`

![Province Registration](vehicle%20insurance%20management%20system%20screenshots/3.%20Saving%20the%20province%20to%20the%20database%20of%20locations.png)

**Test Case**: Added a province to the location hierarchy system.

**Expected Result**: HTTP 200 OK with success message
**Actual Result**: ✅ Location saved successfully

---

### 4. Vehicle Registration (Request)
**Endpoint**: `POST /api/vehicles/save?customerId={customerId}`

![Vehicle Registration Request](vehicle%20insurance%20management%20system%20screenshots/4.%20Saving%20vehicle%20to%20a%20customer.png)

**Test Case**: Registered a vehicle with details (make, model, year, VIN, license plate, color) and linked it to an existing customer.

**Expected Result**: HTTP 201 Created with success message
**Actual Result**: ✅ Vehicle registered successfully

---

### 5. Vehicle Registration (Response)
**Endpoint**: `POST /api/vehicles/save?customerId={customerId}`

![Vehicle Registration Response](vehicle%20insurance%20management%20system%20screenshots/5.%20Saving%20the%20vehicle%20into%20the%20vehicle%20table.png)

**Test Case**: Verified the vehicle was successfully saved to the database with proper customer association.

**Expected Result**: Vehicle data persisted with customer relationship
**Actual Result**: ✅ Vehicle saved with customer reference

---

### 6. Policy Creation
**Endpoint**: `POST /api/policies/save?customerId={customerId}&vehicleId={vehicleId}`

![Policy Creation](vehicle%20insurance%20management%20system%20screenshots/6.%20Saving%20policies%20to%20the%20database%20table.png)

**Test Case**: Created an insurance policy linking a customer and vehicle with policy details (policy number, insurance type, premium amount, start/end dates).

**Expected Result**: HTTP 201 Created with success message
**Actual Result**: ✅ Policy saved successfully

---

### 7. Retrieve All Policies
**Endpoint**: `GET /api/policies/all`

![Get All Policies](vehicle%20insurance%20management%20system%20screenshots/7.%20retrieving%20all%20policies.png)

**Test Case**: Retrieved all insurance policies with pagination support, showing complete policy details including customer and vehicle information.

**Expected Result**: HTTP 200 OK with paginated policy data
**Actual Result**: ✅ Successfully retrieved paginated policies with nested relationships

---

### 8. Claim Filing
**Endpoint**: `POST /api/claims/save?policyId={policyId}`

![Claim Filing](vehicle%20insurance%20management%20system%20screenshots/8.%20Saving%20Claim.png)

**Test Case**: Filed an insurance claim against an existing policy with claim details (claim number, description, amount, date, status).

**Expected Result**: HTTP 201 Created with success message
**Actual Result**: ✅ Claim saved successfully

---

### 9. Retrieve All Claims
**Endpoint**: `GET /api/claims/all`

![Get All Claims](vehicle%20insurance%20management%20system%20screenshots/9.%20Retrieving%20all%20claims.png)

**Test Case**: Retrieved all filed claims with complete information including associated policy details.

**Expected Result**: HTTP 200 OK with array of claim objects
**Actual Result**: ✅ Successfully retrieved all claims with policy relationships

---

### 10. Get Customers by Province
**Endpoint**: `GET /api/customers/byProvince?provinceCode={code}` or `?provinceName={name}`

![Get Customers by Province](vehicle%20insurance%20management%20system%20screenshots/10.%20Getting%20customer%20by%20province%20code%20or%20province%20name.png)

**Test Case**: Filtered customers based on their province location using either province code or province name.

**Expected Result**: HTTP 200 OK with filtered customer list
**Actual Result**: ✅ Successfully retrieved customers from specified province

---

## 📝 Testing Summary

All API endpoints were successfully tested with the following results:

| Endpoint Category | Tests Performed | Status |
|------------------|----------------|--------|
| Customer Management | 3 | ✅ Passed |
| Vehicle Management | 2 | ✅ Passed |
| Policy Management | 2 | ✅ Passed |
| Claim Management | 2 | ✅ Passed |
| Location Management | 2 | ✅ Passed |

### Key Testing Observations:
- ✅ All CRUD operations working correctly
- ✅ Proper validation for unique constraints (email, phone, VIN, license plate)
- ✅ Correct relationship mapping between entities
- ✅ Pagination and sorting functionality working as expected
- ✅ Hierarchical location data properly structured
- ✅ Appropriate HTTP status codes returned

## 🚀 Setup Instructions

### Prerequisites
- Java 21 or higher
- PostgreSQL database
- Maven 3.6+

### Installation Steps

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd VehicleInsuranceManagementSystem
   ```

2. **Configure Database**
   
   Update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/VehicleInsuranceManagementSystem_DB
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Build the project**
   ```bash
   mvn clean install
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

5. **Access the API**
   
   Base URL: `http://localhost:8080/api`

## 📦 Project Structure

```
VehicleInsuranceManagementSystem/
├── src/main/java/_5/IkazeDivin/VehicleInsuranceManagementSystem/
│   ├── config/              # Configuration classes
│   ├── controller/          # REST API controllers
│   ├── domain/              # Entity classes
│   ├── repository/          # JPA repositories
│   ├── service/             # Business logic layer
│   └── VehicleInsuranceManagementSystemApplication.java
├── src/main/resources/
│   └── application.properties
├── vehicle insurance management system screenshots/
│   └── [Postman test screenshots]
└── pom.xml
```

## 👨‍💻 Author

**Ikaze Divin**

## 📄 License

This project is developed as part of Web Technology and Internet coursework.
