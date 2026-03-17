# 🛒 Ecommerce Full Stack Project

## 📌 Overview

This is a full stack ecommerce web application where users can view products, add new products, and upload product images.

---

## ⚙️ Tech Stack

* **Frontend:** React (Vite)
* **Backend:** Spring Boot
* **Database:** H2 Database (in-memory/file-based)

---

## 🚀 Features

* Add new products
* Upload product images
* View product list
* Fetch product images from backend
* REST API integration

---

## 🖥️ How to Run the Project

### 🔹 Backend (Spring Boot)

1. Navigate to backend folder:

```
cd backend
```

2. Run the application:

```
mvn spring-boot:run
```

3. Backend will start at:

```
http://localhost:8080
```

---

### 🔹 Frontend (React)

1. Navigate to frontend folder:

```
cd frontend
```

2. Install dependencies:

```
npm install
```

3. Start the app:

```
npm run dev
```

4. Open:

```
http://localhost:5173
```

---

## 🗄️ H2 Database Usage (IMPORTANT)

This project uses **H2 Database**, which runs locally on your system.

### 👉 Access H2 Console:

```
http://localhost:8080/h2-console
```

### 👉 Default Configuration:

* **JDBC URL:** `jdbc:h2:mem:sky` *(or check application.properties)*
* **Username:** `sa`
* **Password:** *(leave empty)*

### ⚠️ Note:

* Data is **not shared** between users
* Each user gets their **own local database**
* Data may reset on restart (if in-memory mode)

---

## 📂 Project Structure

```
EcommerceProject/
 ├── frontend/
 └── backend/
```

---

## ⚠️ Important Notes

* Images are stored in the database (H2)
* No external database required
* Make sure backend is running before frontend

---

## 📸 Future Improvements

* Use MySQL/PostgreSQL instead of H2
* Deploy application online
* Add authentication (login/signup)
* Improve UI/UX

---

## 👨‍💻 Author

Akash Ganiger
