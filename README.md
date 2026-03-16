<h1 align="center">📝 Blog Platform</h1>

<p align="center">
A modern blog platform built with <b>Java + Spring Boot</b>, secured with <b>Spring Security + JWT</b>, and a frontend developed in <b>React + TypeScript</b>.
</p>

<hr>

<h2>📌 Overview</h2>

<p>
This project is a full-stack blog application designed with a strong focus on
<b>security, maintainability, and clean architecture</b>.
</p>

<p>
The backend is developed using <b>Spring Boot</b> with <b>Spring Security and JWT authentication</b>,
while the frontend uses <b>React with TypeScript</b> to provide a modern and responsive user interface.
</p>

<p>
The application follows a <b>layered architecture</b> with clear separation of concerns,
using <b>DTOs and Mappers</b> to maintain a clean domain model.
</p>

<hr>

<h2>🚀 Technologies</h2>

<h3>Backend</h3>

<ul>
<li>Java 21</li>
<li>Spring Boot</li>
<li>Spring Security</li>
<li>JWT Authentication</li>
<li>Spring Data JPA</li>
<li>PostgreSQL</li>
<li>MapStruct / Custom Mappers</li>
<li>Maven</li>
</ul>

<h3>Frontend</h3>

<ul>
<li>React</li>
<li>TypeScript</li>
<li>Axios</li>
<li>React Router</li>
<li>Vite</li>
</ul>

<hr>

<h2>🔐 Security</h2>

<p>
Security is implemented using <b>Spring Security</b> with <b>JWT (JSON Web Token)</b>.
</p>

<ul>
<li>User authentication via login endpoint</li>
<li>JWT token generation</li>
<li>Stateless authentication</li>
<li>Password encryption using BCrypt</li>
<li>Role-based authorization</li>
</ul>

<hr>

<h2>🏗 Architecture</h2>

<p>
The backend follows a <b>layered architecture</b> to maintain separation of responsibilities and improve maintainability.
</p>

<pre>
src/main/java/com/blog

├── config
│   └── security configuration
│
├── controller
│   └── REST controllers
│
├── service
│   └── business logic
│
├── repository
│   └── JPA repositories
│
├── dto
│   └── request / response objects
│
├── mapper
│   └── entity ↔ dto conversions
│
├── entity
│   └── database models
│
└── security
    └── jwt filters and authentication
</pre>

<hr>

<h2>🔄 Mappers</h2>

<p>
To avoid exposing entities directly, the application uses <b>DTOs</b> and <b>Mappers</b>.
</p>

<ul>
<li>Entity → DTO transformation</li>
<li>DTO → Entity conversion</li>
<li>Cleaner controllers and services</li>
<li>Better separation between persistence and API layers</li>
</ul>

<hr>

<h2>📦 Main Features</h2>

<ul>
<li>User registration</li>
<li>User authentication (JWT)</li>
<li>Create blog posts</li>
<li>Edit posts</li>
<li>Delete posts</li>
<li>List all posts</li>
<li>Protected endpoints</li>
</ul>

<hr>

<h2>⚙️ Running the Backend</h2>

<pre>
git clone https://github.com/your-username/blog-project.git

cd backend

./mvnw spring-boot:run
</pre>

<hr>

<h2>💻 Running the Frontend</h2>

<pre>
cd frontend

npm install

npm run dev
</pre>

<hr>

<h2>📚 API Authentication Example</h2>

<pre>
POST /auth/login

{
  "email": "user@email.com",
  "password": "password"
}
</pre>

<p>
Response:
</p>

<pre>
{
  "token": "jwt-token"
}
</pre>

<hr>

<h2>📊 Future Improvements</h2>

<ul>
<li>Comment system</li>
<li>Post likes</li>
<li>Admin moderation panel</li>
<li>Pagination and search</li>
<li>Docker support</li>
<li>CI/CD pipeline</li>
</ul>

<hr>

<h2>📄 License</h2>



<hr>

<p align="center">
Developed with ❤️ using Spring Boot and React
</p>
