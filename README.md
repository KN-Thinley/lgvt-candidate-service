## 🗳️ candidate-service

This microservice handles candidate management including creation, updating, and deletion of candidates by election admins.

### 🔍 Purpose
- Manage candidate profiles for elections

### ⚙️ Tech Stack
- Spring Boot, Spring Security, JWT
- postgresSQL

## ▶️ How to Run This Service

1. **Clone the repository**:
   ```bash
   git clone git@github.com:KN-Thinley/lgvt-candidate-service.git
   cd lgvt-candidate-service
   ```

2. **Open inside a Docker container** (recommended with VS Code Remote - Containers):
   - Ensure Docker is installed and running.
   - Open the folder in VS Code.
   - When prompted, reopen in the container (or use the `Remote-Containers: Reopen in Container` command).

3. **Run the Spring Boot service** inside the container:
   ```bash
   ./mvnw spring-boot:run
   ```
   Or using Docker Compose:
   ```bash
   docker-compose up --build
   ```

4. **Access the service**:
   - The backend will usually be accessible at `http://localhost:8081`

## 🌐 Live Deployment
- 🔗 [Live Site — Replace this with your actual deployed domain.](https://containerized-candidate-service.onrender.com)
  
## 👥 Project Authors
- **Kinley Norbu Thinley** – Full Stack Developer, Project Manager
- **Kuenzang Namgyel** – Full Stack Developer
