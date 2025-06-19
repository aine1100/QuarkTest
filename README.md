<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  

</head>
<body>

<h1>⚛️ Quark Backend</h1>

<h2>📘 Overview</h2>
<p><strong>Quark Backend</strong> is a lightweight and extensible Spring Boot application designed for user management using a RESTful API. It includes:</p>
<ul>
  <li>🧾 In-memory storage using <code>ConcurrentHashMap</code></li>
  <li>⚙️ RESTful endpoints for creating and retrieving users</li>
  <li>📄 Live, interactive API documentation with <strong>Swagger UI</strong></li>
  <li>✅ Robust validation and error handling</li>
</ul>

<hr/>

<h2>✨ Features</h2>
<ul>
  <li>👤 <strong>User Management</strong>: Create and retrieve users with unique UUIDs.</li>
  <li>✅ <strong>Validation</strong>: Input validation with Jakarta Bean Validation.</li>
  <li>📘 <strong>Swagger UI</strong>: Fully interactive API documentation.</li>
  <li>🧱 <strong>In-Memory Storage</strong>: Fast, temporary storage using <code>ConcurrentHashMap</code>.</li>
  <li>🧩 <strong>Modular Architecture</strong>: Clean service/controller structure.</li>
  <li>🚨 <strong>Exception Handling</strong>: Graceful responses to invalid requests.</li>
</ul>

<hr/>

<h2>🛠️ Technologies Used</h2>
<table>
  <thead>
    <tr><th>Tool</th><th>Description</th></tr>
  </thead>
  <tbody>
    <tr><td>🟧 Java 17+</td><td>Programming language</td></tr>
    <tr><td>🌱 Spring Boot 3.x</td><td>Backend framework</td></tr>
    <tr><td>🧪 Jakarta Validation</td><td>Input validation</td></tr>
    <tr><td>📄 Springdoc OpenAPI 2.6.0</td><td>API documentation</td></tr>
    <tr><td>✍️ Lombok</td><td>Reduces boilerplate code</td></tr>
    <tr><td>⚙️ Maven</td><td>Dependency & build management</td></tr>
  </tbody>
</table>

<hr/>

<h2>📦 Prerequisites</h2>
<ul>
  <li>☕ Java 17+ → <code>java -version</code></li>
  <li>📦 Maven → <code>mvn -version</code></li>
  <li>📬 Postman or <code>cURL</code> → to test endpoints</li>
</ul>

<hr/>

<h2>🚀 Getting Started</h2>
<h3>1️⃣ Clone the repository</h3>
<pre><code>git clone &lt;repository-url&gt;
cd quark-backend
</code></pre>

<h3>2️⃣ Install dependencies</h3>
<pre><code>mvn clean install</code></pre>

<h3>3️⃣ Run the application</h3>
<pre><code>mvn spring-boot:run</code></pre>

<p>➡️ Access the API at: <code>http://localhost:8080/api</code></p>
<p>➡️ Access Swagger UI: <code>http://localhost:8080/api/swagger-ui.html</code></p>

<hr/>

<h2>📁 Project Structure</h2>
<pre><code>quark-backend/
├── src/
│   └── main/
│       ├── java/rw/rca/quark_backend/
│       │   ├── Controller/
│       │   │   └── UserController.java
│       │   ├── Entity/
│       │   │   └── User.java
│       │   ├── Exceptions/
│       │   │   └── UserNotFound.java
│       │   ├── Service/
│       │   │   └── UserService.java
│       │   └── QuarkBackendApplication.java
│       └── resources/
│           ├── application.properties
│           └── messages.properties
├── pom.xml
└── README.md
</code></pre>

<hr/>

<h2>⚙️ Configuration</h2>
<p>Update your <code>application.properties</code>:</p>
<pre><code>spring.application.name=Quark_Backend
server.port=8080
server.servlet.context-path=/api
springdoc.api-docs.path=/v3/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.enabled=true
springdoc.packages-to-scan=rw.rca.quark_backend
springdoc.api-info.title=User Management API
springdoc.api-info.version=1.0.0
springdoc.api-info.description=API for managing users in the Quark Backend
springdoc.api-info.contact.name=Support Team
springdoc.api-info.contact.email=support@example.com
logging.level.org.springframework=INFO
logging.level.rw.rca.quark_backend=DEBUG
spring.messages.basename=messages
spring.messages.encoding=UTF-8
spring.jackson.serialization.indent-output=true
spring.jackson.default-property-inclusion=non_null
</code></pre>

<hr/>

<h2>🔌 API Endpoints</h2>
<h3>📬 Create User</h3>
<pre><code>POST /api/users</code></pre>
<p><strong>Request Body:</strong></p>
<pre><code>{
  "name": "John Doe",
  "email": "john@example.com"
}
</code></pre>

<p><strong>Success Response (201):</strong></p>
<pre><code>{
  "id": "uuid",
  "name": "John Doe",
  "email": "john@example.com"
}
</code></pre>

<h3>🔎 Get User by ID</h3>
<pre><code>GET /api/users/{id}</code></pre>
<pre><code>{
  "id": "uuid",
  "name": "John Doe",
  "email": "john@example.com"
}
</code></pre>

<h3>❗ Error Responses</h3>
<table>
  <tr><th>Status</th><th>Description</th></tr>
  <tr><td>400</td><td>Bad Request (Validation)</td></tr>
  <tr><td>404</td><td>User Not Found</td></tr>
  <tr><td>500</td><td>Internal Server Error</td></tr>
</table>

<hr/>

<h2>🧪 Testing the API</h2>
<h3>Using <code>curl</code></h3>
<p><strong>Create a User:</strong></p>
<pre><code>curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com"}'
</code></pre>

<p><strong>Get a User:</strong></p>
<pre><code>curl -X GET http://localhost:8080/api/users/{user-id}</code></pre>

<blockquote>💡 You can also test everything via <strong>Swagger UI</strong>: <a href="http://localhost:8080/api/swagger-ui.html">http://localhost:8080/api/swagger-ui.html</a></blockquote>

<hr/>

<h2>✅ Validation Rules</h2>
<ul>
  <li><code>name</code> must <strong>not be blank</strong></li>
  <li><code>email</code> must be a <strong>valid email</strong></li>
</ul>

<h3>Sample <code>messages.properties</code></h3>
<pre><code>NotBlank.user.name=Name is required
NotBlank.user.email=Email is required
Email.user.email=Please provide a valid email address
</code></pre>

<hr/>

<h2>🧯 Troubleshooting</h2>
<table>
  <tr><th>Issue</th><th>Solution</th></tr>
  <tr><td>❌ Swagger not loading</td><td>Ensure Springdoc is configured correctly in <code>pom.xml</code></td>
  <tr><td>❌ 404 errors</td><td>Check that you're using <code>/api</code> as base path</td>
  <tr><td>❌ Validation not working</td><td>Ensure <code>@Valid</code> and validation dependencies are present</td>
  <tr><td>🪵 Need logs</td><td>Check console or enable <code>DEBUG</code> for <code>rw.rca.quark_backend</code></td>
</table>

<hr/>

<h2>📄 License</h2>
<p>This project is licensed under the <a href="#">MIT License</a>.</p>

<hr/>

<h2>📬 Contact</h2>
<p>📧 <a href="mailto:ainedushimire@neurolab.cc">ainedushimire@neurolab.cc</a></p>

<hr/>
<p>🧠 <em>Built with care to help you learn and launch faster.</em></p>

</body>
</html>
