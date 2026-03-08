# Rayeva – AI Systems Assignment

AI-powered backend system for **sustainable commerce automation**.

This project implements intelligent modules that help automate **product catalog categorization** and generate **sustainable B2B proposals** using an AI-inspired architecture.

---

# Project Overview

This system demonstrates how AI can assist sustainable commerce platforms by:

- Automatically categorizing eco-friendly products
- Generating SEO tags and sustainability filters
- Creating B2B proposals for sustainable product bundles
- Logging AI prompts and responses for transparency

The system is implemented using **Spring Boot, Java, and H2 Database**.

---

# Tech Stack

## Backend
- Java
- Spring Boot
- Spring Web
- Spring Data JPA

## Database
- H2 In-Memory Database

---

# System Architecture

```
Client / Browser
        ↓
REST Controller
        ↓
Service Layer
        ↓
AI Logic Layer
        ↓
Repository Layer
        ↓
Database (H2)
```

This architecture ensures **clear separation between AI logic and business logic**, as required by the assignment.

---

# Implemented Modules

## Module 1 – AI Auto Category & Tag Generator

Automatically analyzes product information and generates:

- Primary category
- Sub-category
- SEO tags
- Sustainability filters

### Example Output

```json
{
  "category": "Kitchenware",
  "subCategory": "Food Containers",
  "seoTags": "eco-friendly, bamboo container, reusable lunch box",
  "sustainabilityFilters": "plastic-free, biodegradable"
}
```

The result is stored in the **Product** table.

---

## Module 2 – AI B2B Proposal Generator

Generates sustainable B2B product proposals based on company type and budget.

Outputs include:

- Recommended product mix
- Budget allocation
- Cost breakdown
- Sustainability impact summary

### Example Output

```json
{
  "productMix": "Bamboo Cups (100 units), Compostable Plates (200 units)",
  "budgetBreakdown": "Bamboo Cups: ₹2000, Compostable Plates: ₹3000",
  "impactSummary": "Using bamboo and compostable products reduces plastic waste by approx 4kg."
}
```

The generated proposal is stored in the **Proposal** table.

---

# AI Prompt + Response Logging

All AI interactions are logged in the **AILog** table including:

- Module name
- Prompt input
- Generated response
- Timestamp

This improves **traceability, monitoring, and debugging**.

---

# Modules (Architecture Only)

## Module 3 – AI Impact Reporting Generator

### Architecture Design

```
Order Data
     ↓
Impact Calculation Engine
     ↓
Plastic Saved Calculation
Carbon Avoided Calculation
Local Sourcing Impact
     ↓
Impact Summary Generator
```

### Example Output

```json
{
  "plastic_saved": "4 kg",
  "carbon_avoided": "12 kg CO2",
  "impact_summary": "This order prevented 4kg of plastic waste."
}
```

---

## Module 4 – AI WhatsApp Support Bot

### Architecture Design

```
Customer
   ↓
WhatsApp API (Twilio)
   ↓
Spring Boot Webhook
   ↓
Order Service
   ↓
Database
```

### Capabilities

- Order status queries
- Return policy information
- Refund escalation
- AI conversation logging

---

# API Endpoints

### Product Category Generator

```
GET /api/products/test-product
```

Generates AI-based category information for a sample product.

---

### B2B Proposal Generator

```
GET /api/proposals/test-proposal
```

Generates a sustainable B2B proposal.

---

# Database Tables

```
PRODUCT
PROPOSAL
AILOG
```

---

# How to Run the Project

### 1 Clone the repository

```
git clone https://github.com/YOUR_USERNAME/rayeva-ai-system.git
```

### 2 Navigate to the project

```
cd rayeva-ai-system
```

### 3 Run the Spring Boot application

```
./mvnw spring-boot:run
```

### 4 Test the APIs

Open browser:

```
http://localhost:8080/api/products/test-product
```

or

```
http://localhost:8080/api/proposals/test-proposal
```

---

# Demo

The demo video demonstrates:

- AI product categorization
- B2B proposal generation
- Database storage in H2 console

---

# Author

**Chetan Satvik**  
B.Tech – Computer Science
