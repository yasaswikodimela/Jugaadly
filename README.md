<div align="center"><!-- Add the official logo at docs/assets/logo.png, then uncomment the line below. -->
<!-- <img src="docs/assets/logo.png" alt="Jugaadly logo" width="130" /> -->JUGAADLY
Don't Waste It. Jugaad It.
A B2B Reusable Surplus Material Marketplace

Connecting surplus materials with new opportunities through a circular economy.





Team Lyra · Tech for Change Hackathon 2026 · Problem Statement 04

Overview · Features · Screenshots · Architecture · Setup · Contributors
<!-- Add the actual deployed application URL here when deployment is verified. -->
<!-- [Live Demo](https://YOUR-DEPLOYED-APPLICATION-URL) --></div>Overview
Jugaadly is a web-based marketplace that connects businesses and organizations with reusable surplus materials to potential buyers and reuse partners.

Manufacturers, repair businesses, event organizers, and community organizations often generate reusable offcuts, packaging, fixtures, and equipment. Jugaadly provides a centralized platform to discover, list, request, negotiate, and exchange these materials instead of discarding them.

The platform is built around structured exchanges, accountable handovers, and resource sharing.
Problem Statement
Problem Statement 04 — ReLoop Market: Reusable Materials Marketplace

Reusable surplus materials often remain unused because businesses lack a structured and accessible platform for finding suitable reuse partners. Meanwhile, other organizations purchase materials that may already be available locally.

Jugaadly addresses this gap by connecting suppliers and buyers through one marketplace and coordinating material exchanges from discovery to handover.
Objectives
- Reduce unnecessary disposal of reusable materials.
- Connect suppliers with businesses seeking affordable reusable resources.
- Improve material discoverability through structured listings and filters.
- Enable transparent communication, negotiation, and exchange tracking.
- Support trust through handover confirmation, reviews, and issue reporting.
- Encourage responsible resource consumption and a circular economy.
Key Features
Module	Functionality
Authentication	User registration, login, JWT-based authentication, and protected access.
Business Profiles	Manage personal and organization details, with supporting business documents where applicable.
Marketplace	Browse available materials, search listings, filter by category, and inspect material details.
Listing Management	Create and manage material listings with images, descriptions, quantities, condition, price and pickup availability where applicable.
Requests & Negotiation	Submit material requests, review incoming and outgoing requests, and exchange offers or counter-offers.
Transactional Chat	Request-linked conversation history and WebSocket/STOMP-based real-time communication.
Exchange Management	Reserve agreed material quantities, schedule collection and track exchange status.
Handover	Separate supplier and buyer confirmation, with supporting evidence, to make transaction completion accountable.
Notifications	View updates related to exchange requests, handovers and marketplace activity.
Reviews & Moderation	Designed to support post-exchange reviews, listing flags, dispute reporting and administrative review.
The full end-to-end behavior of each module should be validated against the current deployment. Review display, moderation, report analytics, and external-service availability may depend on the latest integration status.

One ordinary user account can act as a supplier in one exchange and a buyer in another. Administrator privileges are separate from those marketplace roles.
Supported material categories
Examples include manufacturing and industrial materials, construction and building materials, automotive and repair, packaging and logistics, electrical and electronics, furniture and woodworking, textiles and garments, events and exhibition materials, agriculture and food processing, and office and commercial equipment.
Application Screenshots
<!--
Replace the screenshot files with actual screenshots captured from the working application.
Keep the filenames below unchanged or update the relative paths to match your files.
Do not expose private account information, API keys, tokens or confidential documents.
-->Home Page	Authentication
"<img src=""docs/screenshots/homepage.png"" alt=""Jugaadly home page"" width=""100%"">"	"<img src=""docs/screenshots/login.png"" alt=""Login or registration screen"" width=""100%"">"
Brand introduction and category navigation	Secure user access
Marketplace	Material Details
"<img src=""docs/screenshots/marketplace.png"" alt=""Marketplace and material discovery"" width=""100%"">"	"<img src=""docs/screenshots/material-details.png"" alt=""Material details page"" width=""100%"">"
Search, categories and available listings	Quantity, condition and pickup details
Create Listing	Negotiation and Chat
"<img src=""docs/screenshots/create-listing.png"" alt=""Material listing creation form"" width=""100%"">"	"<img src=""docs/screenshots/negotiation.png"" alt=""Request negotiation and chat"" width=""100%"">"
Publish reusable surplus materials	Request-linked communication and offers
Exchange Management	User Profile
"<img src=""docs/screenshots/exchanges.png"" alt=""Exchange tracking and handover"" width=""100%"">"	"<img src=""docs/screenshots/profile.png"" alt=""User profile and activity dashboard"" width=""100%"">"
Collection and handover tracking	Personal listings, requests and activity
Material Exchange Workflow
```mermaid
flowchart TD
    A["Supplier posts material"] --> B["Buyer discovers listing"]
    B --> C["Buyer submits quantity request"]
    C --> D["Request and offer negotiation"]
    D --> E{"Offer accepted?"}
    E -- "Revise terms" --> D
    E -- "Reject / cancel" --> X["Request closed"]
    E -- Yes --> F["Reserve agreed quantity"]
    F --> G["Schedule collection"]
    G --> H["Supplier and buyer confirm handover"]
    H --> I{"Confirmations match?"}
    I -- Yes --> J["Verified exchange completed"]
    I -- No --> K["Dispute / verification review"]
    J --> L["Review and reuse records"]
```
The agreed quantity is reserved when an offer is accepted. An exchange is not considered completed solely because a collection has been scheduled.
System Architecture
```mermaid
flowchart LR
    U["Buyer / Supplier / Admin"] --> R["React + Vite frontend"]
    R -->|"REST API + JWT"| S["Spring Boot backend"]
    R -. "STOMP / WebSocket" .-> S
    S --> J["Spring Data JPA / Hibernate"]
    J --> M[("MySQL")]
    S --> C["Cloudinary media storage"]
    S -. "Optional integrations" .-> E["Email / Maps"]
```
Layer	Responsibility
Frontend	Responsive UI, marketplace navigation, forms, dashboards and API interaction
API & Security	REST endpoints, JWT authentication, access control and request validation
Service Layer	Marketplace rules, negotiation, inventory reservation and exchange lifecycle
Persistence Layer	JPA repositories and transactional access to MySQL
Integration Layer	Media storage, real-time communication, and configured external services
Technology Stack
Layer	Technologies
Frontend	React, Vite, JavaScript, HTML, Tailwind CSS, React Router
API Communication	Axios, REST APIs
Backend	Java, Spring Boot, Spring Web
Database	MySQL
ORM	Spring Data JPA, Hibernate
Authentication	Spring Security, JWT, BCrypt
Validation	Jakarta Bean Validation
Real-time Communication	WebSocket, STOMP
Media Management	Cloudinary
External Integrations	Email and Google Maps services, when configured
Development Tools	Git, GitHub, VS Code, Postman, MySQL Workbench
Use the Java and Spring Boot versions defined in backend/pom.xml, rather than assuming a version from an older project description.
Database Design
The relational database separates marketplace entities to maintain structured information and referential integrity.
Core Entity	Purpose
users, business_profiles	Account and organization details
categories, subcategories	Material classification
material_listings, listing_images	Listings and media references
exchange_requests, offer_history	Material requests and negotiation history
exchanges, handover_confirmations	Accepted agreements and handover records
inventory_movements	Quantity reservation, release and completion records
chat_messages, notifications	Request-linked communication and activity alerts
Additional database scripts may cover reviews, flags and related marketplace functions. Refer to the current SQL scripts for the authoritative schema.
<!-- Export the actual database ER diagram to docs/assets/erd.png and uncomment:
![Jugaadly database ER diagram](docs/assets/erd.png)
-->Project Structure
Jugaadly/
├── frontend/
│   ├── public/
│   ├── src/
│   └── package.json
├── backend/
│   ├── src/main/java/
│   ├── src/main/resources/
│   ├── pom.xml
│   └── mvnw.cmd
├── database/
│   └── SQL scripts
├── docs/
│   ├── assets/
│   └── screenshots/
├── README.md
└── .gitignore
Getting Started
Prerequisites
- Git
- Java Development Kit compatible with backend/pom.xml
- MySQL Server and optional MySQL Workbench
- Node.js and npm compatible with frontend/package.json
- Maven or the included Maven wrapper
1. Clone the repository
git clone https://github.com/yasaswikodimela/Jugaadly.git
cd Jugaadly
2. Initialize the database
1. Open MySQL Workbench or another MySQL client and connect to your local server.
2. Execute the base schema SQL in the database/ directory.
3. Apply the required additional SQL scripts or migrations in dependency order.
4. Verify that the jugaadly database and its required tables exist.
3. Run the backend
Open a terminal in the repository root. For Windows PowerShell:
cd backend

$env:DB_URL="jdbc:mysql://localhost:3306/jugaadly"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="<your-local-database-password>"
$env:JWT_SECRET="<your-secure-generated-jwt-secret>"

.\mvnw.cmd spring-boot:run
For macOS or Linux, set the same environment variables using your shell and run ./mvnw spring-boot:run.

The default local backend URL is http://localhost:8080, unless configuration overrides it.

Configure Cloudinary and any required email/maps credentials according to the current application.properties and environment configuration. Never place real credentials in this README, commit them to Git or expose them in screenshots.
4. Run the frontend
Open another terminal from the repository root.
cd frontend
npm install
Create a local .env.local file in the frontend directory using the project's environment example:
VITE_API_BASE_URL=http://localhost:8080
VITE_WS_URL=ws://localhost:8080/ws
Then start the development server:
npm run dev
Open the local URL printed by Vite and ensure the frontend origin matches the backend's CORS configuration.
5. Verify the application
- Register and sign in with a test account.
- Confirm that the marketplace retrieves records from the backend.
- Create a test material listing and check image upload.
- Use a separate buyer session to submit a request and negotiate terms.
- Accept the request, schedule collection and test both handover confirmations.
- Verify the associated database records and inventory updates.
Run the available tests and check server logs before presenting or deploying the application.
Sustainability & SDG Alignment
Jugaadly supports the principles of:
Sustainable Development Goal	Project contribution
SDG 12 – Responsible Consumption and Production	Encouraging material reuse and reducing unnecessary disposal
SDG 9 – Industry, Innovation and Infrastructure	Improving resource sharing and coordination among businesses
Verified exchanged quantities can be recorded by material category, quantity unit and reporting period. Listed or reserved quantities should not be represented as completed reuse, and environmental savings should only be claimed when supported by evidence.
Future Enhancements
- Intelligent material recommendations and AI-assisted categorization.
- Improved location-based discovery and matching.
- Advanced circularity analytics and reporting.
- Expanded trust, review and dispute-resolution tools.
- Logistics coordination and mobile-first access.
Contributors
Team Lyra — Tech for Change Hackathon 2026

Jugaadly is a collaborative full-stack project covering product design, frontend development, backend services, database modelling, API integrations and testing.

See the GitHub contributors for the repository's recorded contributions.
<!-- Add the four confirmed team-member names and GitHub profile links here. --><div align="center">Don't Waste It. Jugaad It.

Building a more resource-efficient future, one material exchange at a time.
</div>
