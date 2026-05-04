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

## End Point
URL: http://localhost:8080/getPostsUploaded?page=1&size=5
URL: http://localhost:8080/getPostsByUser?postBy=alice

---

## Output
<img width="758" height="755" alt="image" src="https://github.com/user-attachments/assets/a4a584c8-6d80-4347-8648-b01f2caea440" />
<img width="727" height="915" alt="image" src="https://github.com/user-attachments/assets/942ad716-26a8-4750-9701-420df009a8a0" />




