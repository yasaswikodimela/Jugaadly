# <div align="center">JUGAADLY</div>

<div align="center">

### Don't Waste It. Jugaad It.

**A B2B Marketplace for Reusable Surplus Materials**

Turning unused resources into valuable opportunities.

[![Live Demo](https://img.shields.io/badge/LIVE_DEMO-Explore_Jugaadly-C65D2E?style=for-the-badge&logo=vercel&logoColor=white)](https://jugaadly.vercel.app/)

![Hackathon](https://img.shields.io/badge/Tech_for_Change-Hackathon_2026-B87333?style=flat-square)
![Team](https://img.shields.io/badge/Team-Lyra-2E2E2E?style=flat-square)
![Problem Statement](https://img.shields.io/badge/Problem_Statement-04-C65D2E?style=flat-square)

[About](#-about-jugaadly) •
[Features](#-key-features) •
[Screenshots](#-application-preview) •
[Tech Stack](#-technology-stack) •
[Setup](#-getting-started) •
[Contributors](#-contributors)

</div>

---

## 🌍 About Jugaadly

Businesses often discard usable surplus materials while other organizations purchase similar resources at higher costs.

**Jugaadly bridges this gap** by connecting businesses, suppliers and buyers through a centralized marketplace for discovering, negotiating and exchanging reusable materials.

Our mission is to reduce waste, encourage responsible consumption and build a collaborative circular economy.

---

## ✨ Key Features

| Feature | Description |
| :--- | :--- |
| 🔐 Authentication | Secure registration and JWT-based login |
| 🏪 Marketplace | Discover, search and filter available materials |
| 📦 Material Listings | Publish surplus materials with images, quantities and pricing |
| 🤝 Negotiation | Exchange requests, offers and counter-offers |
| 💬 Real-Time Chat | Buyer-supplier communication through WebSocket |
| 📍 Collection Scheduling | Coordinate material pickup and collection |
| ✅ Verified Handover | Separate buyer and supplier confirmations |
| 🔔 Notifications | Stay informed about requests and exchange activities |
| 👤 Business Profiles | Manage organization and account information |

---

## 📸 Application Preview

### 🏠 Homepage

<div align="center">
  <img src="docs/screenshots/homepage.png.jpeg" alt="Jugaadly Homepage" width="100%">
</div>

<br>

<table>
  <tr>
    <td width="50%" align="center">
      <b>🏪 Material Marketplace</b><br><br>
      <img src="docs/screenshots/marketplace.png.jpeg" alt="Marketplace" width="100%">
    </td>
    <td width="50%" align="center">
      <b>📦 Material Details</b><br><br>
      <img src="docs/screenshots/material-details.png.jpeg" alt="Material Details" width="100%">
    </td>
  </tr>
  <tr>
    <td width="50%" align="center">
      <b>➕ Create Listing</b><br><br>
      <img src="docs/screenshots/create-listing.png.jpeg" alt="Create Listing" width="100%">
    </td>
    <td width="50%" align="center">
      <b>🤝 Negotiations</b><br><br>
      <img src="docs/screenshots/negotiation.png.jpeg" alt="Negotiations" width="100%">
    </td>
  </tr>
  <tr>
    <td width="50%" align="center">
      <b>🔄 My Exchanges</b><br><br>
      <img src="docs/screenshots/exchanges.png.jpeg" alt="Exchanges" width="100%">
    </td>
    <td width="50%" align="center">
      <b>👤 User Profile</b><br><br>
      <img src="docs/screenshots/profile.png.jpeg" alt="Profile" width="100%">
    </td>
  </tr>
</table>

---

## 🔄 How It Works

```mermaid
flowchart LR
    A[Supplier Lists Material] --> B[Buyer Discovers Material]
    B --> C[Exchange Request]
    C --> D[Negotiation]
    D --> E[Offer Acceptance]
    E --> F[Collection Scheduling]
    F --> G[Dual Handover Confirmation]
    G --> H[Exchange Completed]

    classDef brand fill:#C65D2E,color:#ffffff,stroke:#843619
    classDef neutral fill:#EFE4D0,color:#2E2E2E,stroke:#B87333
    class A,H brand
    class B,C,D,E,F,G neutral
```

---

## 🛠 Technology Stack

<div align="center">

### Frontend

![React](https://img.shields.io/badge/React-20232A?style=for-the-badge&logo=react&logoColor=61DAFB)
![Vite](https://img.shields.io/badge/Vite-646CFF?style=for-the-badge&logo=vite&logoColor=white)
![Tailwind CSS](https://img.shields.io/badge/Tailwind_CSS-06B6D4?style=for-the-badge&logo=tailwindcss&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=for-the-badge&logo=javascript&logoColor=black)
![Axios](https://img.shields.io/badge/Axios-5A29E4?style=for-the-badge&logo=axios&logoColor=white)

### Backend

![Java](https://img.shields.io/badge/Java-E76F00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-202020?style=for-the-badge&logo=jsonwebtokens&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white)

### Database & Services

![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Cloudinary](https://img.shields.io/badge/Cloudinary-3448C5?style=for-the-badge&logo=cloudinary&logoColor=white)
![WebSocket](https://img.shields.io/badge/WebSocket-2E2E2E?style=for-the-badge)
![STOMP](https://img.shields.io/badge/STOMP-B87333?style=for-the-badge)
![Vercel](https://img.shields.io/badge/Vercel-000000?style=for-the-badge&logo=vercel&logoColor=white)

</div>

---

## 🏗 System Architecture

```mermaid
flowchart TD
    U[Users and Organizations] --> F[React Frontend]
    F -->|REST API and JWT| B[Spring Boot Backend]
    F <-->|WebSocket and STOMP| B
    B --> S[Spring Security]
    B --> J[Spring Data JPA]
    J --> D[(Relational Database)]
    B --> C[Cloudinary Media Storage]

    classDef brand fill:#C65D2E,color:#ffffff,stroke:#843619
    classDef neutral fill:#EFE4D0,color:#2E2E2E,stroke:#B87333
    class F,B brand
    class U,S,J,D,C neutral
```

---

## 🗄️ Database Design

The relational database manages:

- Users and business profiles
- Categories and material listings
- Exchange requests and offer history
- Chat messages and notifications
- Exchanges and handover confirmations
- Inventory movements and reviews

Primary keys, foreign keys and constraints help maintain data consistency and integrity.

---

## 📂 Project Structure

```text
Jugaadly/
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── api/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── context/
│   │   └── routes/
│   └── package.json
├── backend/
│   ├── src/main/java/
│   ├── src/main/resources/
│   └── pom.xml
├── database/
├── docs/
│   └── screenshots/
├── README.md
└── .gitignore
```

---

## 🚀 Getting Started

### Prerequisites

- Git
- Compatible Java JDK
- Maven or Maven Wrapper
- Node.js and npm
- MySQL-compatible database

### 1. Clone the repository

```bash
git clone https://github.com/yasaswikodimela/Jugaadly.git
cd Jugaadly
```

### 2. Configure the database

- Create the `jugaadly` database.
- Execute the required SQL scripts from the `database/` directory.
- Configure the database connection and required environment variables.
- Configure the JWT secret and external service credentials on the backend.

### 3. Start the backend

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

Default backend URL: `http://localhost:8080`

### 4. Start the frontend

Open another terminal from the project root.

```bash
cd frontend
npm install
npm run dev
```

Configure the frontend API and WebSocket URLs using the provided environment configuration.

Default frontend URL: `http://localhost:5173`

> Never commit database passwords, JWT secrets or private API credentials to GitHub.

---

## 🌱 Sustainability Impact

Jugaadly supports the principles of a circular economy and aligns with:

| Sustainable Development Goal | Contribution |
| :--- | :--- |
| 🏭 SDG 9 — Industry, Innovation and Infrastructure | Digital collaboration between businesses |
| ♻️ SDG 12 — Responsible Consumption and Production | Material reuse and waste reduction |
| 🌎 SDG 13 — Climate Action | Potential reduction in environmental impact through reuse |

---

## 🔮 Future Enhancements

- Intelligent material recommendations
- Advanced location-based discovery
- Environmental impact analytics
- Improved verification and trust mechanisms
- AI-assisted material categorization
- Scalable logistics integrations

---

## 👥 Contributors

<div align="center">

<a href="https://github.com/yasaswikodimela/Jugaadly/graphs/contributors">
  <img src="https://contrib.rocks/image?repo=yasaswikodimela/Jugaadly" alt="Jugaadly Contributors">
</a>

**Team KanyaRaasi — Tech for Change Hackathon 2026**

[View all contributors](https://github.com/yasaswikodimela/Jugaadly/graphs/contributors)

</div>

---

<div align="center">

### ♻️ Don't Waste It. Jugaad It.

**Built for businesses. Designed for sustainability.**

[![Explore Jugaadly](https://img.shields.io/badge/Explore_Jugaadly-C65D2E?style=for-the-badge)](https://jugaadly.vercel.app/)

</div>
