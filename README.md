# 🚀 Scalable Social Networking API

A high-performance Spring Boot REST API designed to solve database timeout issues by implementing an efficient **Pagination Strategy** for massive datasets.

---

## 📝 The Challenge
When a database table (like `Posts`) contains millions of records, requesting all data at once causes the API to time out and the server to run out of memory. This project demonstrates how to retrieve data in small, manageable chunks to keep the system stable.

---

## 🛠️ Tech Stack
*   **Java 21**
*   **Spring Boot**
*   **Spring Data JPA** (for Paging & Sorting)
*   **H2 Database** (In-memory, no setup required)

---

## 📂 Project Structure
```text
SocialNetworkingApi/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/calsoft/api/
│   │   │       ├── controller/
│   │   │       │   └── PostController.java
│   │   │       ├── dto/
│   │   │       │   └── PostResponse.java
│   │   │       ├── entity/
│   │   │       │   └── Post.java
│   │   │       ├── repository/
│   │   │       │   └── PostRepository.java
│   │   │       ├── service/
│   │   │       │   └── PostService.java
│   │   │       └── SocialNetworkingApiApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── data.sql
├── pom.xml
└── README.md

```

---

