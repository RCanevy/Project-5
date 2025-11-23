# Task Manager – Spring Boot API & Angular Frontend

A full-stack task management application built with **Spring Boot**, **H2**, and **Angular**.  
The backend provides a clean REST API for creating, retrieving, updating, and deleting tasks, while the frontend offers a responsive interface for interacting with the system.

This project demonstrates full-stack development with modern Java, Spring Boot, Angular 18, REST API design, TypeScript, reactive UI updates, and clean architectural separation.

---

## 🚀 Features

### **Backend – Spring Boot**
- RESTful API for task management  
- Persistent layer with Spring Data JPA  
- H2 in-memory database with auto-generated schema  
- Clear layered architecture (Model → Repository → Service → Controller)  
- CORS configuration for frontend integration  
- Fast development workflow with automatic restart  

### **Frontend – Angular**
- Angular standalone components (no classical NgModules)  
- `TaskList` and `TaskForm` components  
- Service-based architecture using Angular’s HttpClient  
- Reactive UI updates when creating, completing, or deleting tasks  
- Clean, minimal styling and simple UX  

---

## 🧱 Tech Stack

**Backend**
- Java 21  
- Spring Boot 3.x  
- Spring Web  
- Spring Data JPA  
- H2 Database  

**Frontend**
- Angular 18  
- TypeScript  
- Vite Dev Server  
- Angular HttpClient  

---

## 📡 API Endpoints

### `GET /api/tasks`
Fetch all tasks.

### `POST /api/tasks`
Create a new task.  
Example body:
```json
{
  "title": "Write documentation",
  "description": "Add full project details",
  "completed": false
}
PUT /api/tasks/{id}/complete
Mark a task as completed.

DELETE /api/tasks/{id}
Delete a task by ID.

▶️ Running the Application
Backend
bash
Copy code
cd task-manager-api
mvn spring-boot:run
Runs on:

arduino
Copy code
http://localhost:8080
Frontend
bash
Copy code
cd task-manager-ui
ng serve
Runs on:

arduino
Copy code
http://localhost:4200
🗂️ Folder Structure
css
Copy code
task-manager-api/
 └── src/main/java/com/rcanevy/task_manager_api/
      ├── model/
      ├── repository/
      ├── service/
      └── controller/

task-manager-ui/
 └── src/app/
      ├── components/
      │    ├── task-form/
      │    └── task-list/
      └── services/
💾 Data Note
This project uses an H2 in-memory database; data resets when the backend restarts.