# Rally - Agile Task Management Reimagined

![Star](https://img.shields.io/github/stars/devtron/rally?style=social)
![License](https://img.shields.io/badge/License-MIT-blue.svg)
![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.7-6DB33F?logo=spring&logoColor=white)
![React](https://img.shields.io/badge/React-19-61DAFB?logo=react&logoColor=black)
![Vite](https://img.shields.io/badge/Vite-5.0-646CFF?logo=vite&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Enabled-2496ED?logo=docker&logoColor=white)

> **Rally** is a powerful, modern task management solution designed to streamline your workflow. Built with performance and scalability in mind, it combines a robust Spring Boot backend with a dynamic React frontend to deliver a seamless user experience.

---

## 🚀 Features

-   **Smart Task Management**: Create, read, update, and delete tasks with ease.
-   **Lists & Organization**: Group tasks into lists for better project organization.
-   **Progress Tracking**: Visual progress bars and status updates.
-   **Modern UI/UX**: clean, responsive interface built with React and Tailwind-like styling.
-   **Robust Backend**: Secure and efficient API built on Spring Boot 3.5.
-   **Containerized**: Easy deployment with Docker Compose.

## 🛠 Tech Stack

### Backend
-   **Language**: Java 21
-   **Framework**: Spring Boot 3.5.7
-   **Database**: PostgreSQL
-   **Build Tool**: Maven

### Frontend
-   **Library**: React 19
-   **Build Tool**: Vite
-   **Styling**: CSS Modules / Standard CSS
-   **HTTP Client**: Axios

### DevOps
-   **Containerization**: Docker & Docker Compose

---

## 🏁 Getting Started

Follow these instructions to get a copy of the project up and running on your local machine for development and testing purposes.

### Prerequisites

Ensure you have the following installed:
-   **Java 21 SDK**
-   **Node.js** (v18 or higher)
-   **Docker Desktop**

### Installation

1.  **Clone the repository**
    ```bash
    git clone https://github.com/devtron/rally.git
    cd rally
    ```

2.  **Start the Database**
    Use Docker Compose to spin up the PostgreSQL database.
    ```bash
    docker-compose up -d
    ```

3.  **Run the Backend**
    Open a new terminal in the root directory and run:
    ```bash
    ./mvnw spring-boot:run
    ```
    The backend server will start on `http://localhost:8080`.

4.  **Run the Frontend**
    Open a new terminal and navigate to the `frontend` directory:
    ```bash
    cd frontend
    npm install
    npm run dev
    ```
    The application will be accessible at `http://localhost:5173`.

## 📂 Project Structure

```
rally/
├── docker-compose.yml       # Database configuration
├── pom.xml                  # Backend dependencies
├── src/                     # Spring Boot source code
│   ├── main/java/com/devtron/rally
│   │   ├── config/          # App configuration
│   │   ├── controllers/     # REST Controllers
│   │   ├── domain/          # Entities
│   │   ├── services/        # Business Logic
│   │   └── ...
│   └── resources/
│       └── application.properties
└── frontend/                # React Frontend
    ├── package.json         # Frontend dependencies
    ├── vite.config.js       # Build config
    └── src/
        ├── components/      # Reusable UI components
        └── App.jsx          # Main application component
```

## 🤝 Contributing

Contributions are what make the open-source community such an amazing place to learn, inspire, and create. Any contributions you make are **greatly appreciated**.

1.  Fork the Project
2.  Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3.  Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4.  Push to the Branch (`git push origin feature/AmazingFeature`)
5.  Open a Pull Request

## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.

---

<p align="center">
  Built with ❤️ by the Rally Team
</p>
