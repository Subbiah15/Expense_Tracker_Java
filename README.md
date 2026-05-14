<div align="center">
  <img src="https://raw.githubusercontent.com/phosphor-icons/core/main/assets/regular/wallet-regular.svg" width="80" alt="Nexus Logo"/>
  <h1>Nexus Expense Tracker</h1>
  <p><b>A Premium, Full-Stack Personal Finance & Budget Management Application</b></p>
  
  [![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
  [![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2-6DB33F?style=for-the-badge&logo=spring&logoColor=white)](https://spring.io/projects/spring-boot)
  [![HTML & CSS](https://img.shields.io/badge/Glassmorphism_UI-0d1117?style=for-the-badge&logo=css3&logoColor=58a6ff)](https://developer.mozilla.org/)
  [![Chart.js](https://img.shields.io/badge/Chart.js-FF6384?style=for-the-badge&logo=chartdotjs&logoColor=white)](https://www.chartjs.org/)
</div>

<br/>

## ✨ Overview

**Nexus Expense Tracker** is a beautifully designed, modern web application that allows you to track your daily income and expenses with precision. It features a stunning **dark-themed glassmorphic UI**, seamless user experience without page reloads (SPA), and a robust backend powered by **Java Spring Boot**.

All financial data is processed through RESTful APIs and securely persisted locally using an embedded **H2 Database**, making it incredibly lightweight and easy to run anywhere.

---

## 🚀 Features

### 💻 Frontend (The "Nexus" UI)
- **Glassmorphic Aesthetics**: Frosted glass panels, vibrant background gradients, and smooth hover animations.
- **Dynamic Dashboard**:
  - **Income vs. Expense Bar Chart** (visualize your cash flow).
  - **Expense by Category Doughnut Chart** (understand where your money goes).
- **Single Page Application (SPA)**: Instantly add, edit, and delete transactions without ever reloading the browser.
- **Filtering**: Quickly filter your transaction history by `All`, `Income`, or `Expense`.

### ⚙️ Backend (Java Spring Boot)
- **RESTful API**: Clean, standard endpoints (`/api/transactions`, `/api/dashboard/summary`) for all operations.
- **H2 Embedded Database**: No external SQL servers required. Data is saved automatically to the `/data` folder.
- **Data Aggregation**: The backend calculates total balances and dynamically groups expenses by category to feed the frontend charts.

---

## 🛠️ Complete CRUD Operations

Nexus handles full CRUD (Create, Read, Update, Delete) for your transactions:

| Operation | Description | API Endpoint | Method |
|-----------|-------------|--------------|--------|
| **Create** | Add a new Income or Expense record with amount, date, and category. | `/api/transactions` | `POST` |
| **Read** | View all your recent transactions dynamically fetched and sorted by date. | `/api/transactions` | `GET` |
| **Update** | Click the **Edit (Pencil)** icon to modify the details of an existing transaction. | `/api/transactions/{id}` | `PUT` |
| **Delete** | Click the **Delete (Trash)** icon to permanently remove a transaction. | `/api/transactions/{id}` | `DELETE` |

---

## 🖥️ How to Run Locally

Because this project uses the Maven Wrapper (`mvnw`), you **do not** need to install Maven on your machine. You only need Java 17 or higher installed!

### Method 1: The One-Click Script (Windows)
1. Clone or download this repository.
2. Double-click the `run.bat` file.
3. The server will start automatically.
4. Open your browser and go to: `http://localhost:8080`

### Method 2: Command Line (Windows/Mac/Linux)
1. Open your terminal and navigate to the project directory:
   ```bash
   cd Personal_Expense_Tracker_JAVA
   ```
2. Build and run the project using the Maven Wrapper:
   - On **Windows**:
     ```bash
     .\mvnw.cmd spring-boot:run
     ```
   - On **Mac/Linux**:
     ```bash
     ./mvnw spring-boot:run
     ```
3. Open your browser and navigate to `http://localhost:8080`.

---

## 📂 Project Structure

```text
Personal_Expense_Tracker_JAVA/
├── src/
│   └── main/
│       ├── java/com/expense/tracker/
│       │   ├── model/Transaction.java         # Entity Model
│       │   ├── repository/TransactionRepo...  # Database Layer
│       │   ├── controller/TransactionCont...  # CRUD REST API
│       │   └── controller/DashboardContro...  # Analytics API
│       │
│       └── resources/
│           ├── application.properties         # H2 Database Config
│           └── static/
│               ├── index.html                 # Glassmorphism UI
│               ├── css/style.css              # Custom Styling
│               ├── js/app.js                  # Frontend Logic & CRUD
│               └── js/charts.js               # Chart.js Integration
│
├── data/                                      # Local H2 Database Files (Auto-generated)
├── .gitignore
├── pom.xml                                    # Dependencies
└── run.bat                                    # Quick Start Script
```

---

<div align="center">
  <i>Built with ❤️ using Java & Vanilla HTML/JS/CSS</i>
</div>
