# Krikbuzz Live 🏏

A full-stack cricket live-score application built using React, Spring Boot and PostgreSQL. Users can view match information, follow live scores, participate in match chats, make predictions and compete on the leaderboard.

## 🚀 Live Demo

- **Frontend:** https://krikbuzz-frontend-henna.vercel.app
- **Backend:** https://krikbuzz-backend-5f21.onrender.com

## 🛠️ Technology Stack

**Frontend**

- React.js
- JavaScript
- Bootstrap
- Axios
- React Router
- STOMP.js
- SockJS

**Backend**

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT Authentication
- REST APIs
- WebSocket

**Database and Deployment**

- PostgreSQL
- Neon Database
- Render
- Vercel
- Git and GitHub

## ✨ Features

1. User registration and login with JWT authentication.
2. View available cricket matches.
3. View live match scores.
4. Ball-by-ball commentary.
5. Match-wise live chat using WebSockets.
6. Predict runs for upcoming deliveries.
7. Prediction history and points calculation.
8. Leaderboard with user rankings.
9. Protected APIs and authenticated access.
10. Responsive user interface.

## 📁 Project Structure

```text
Krikbuzz-Live/
│
├── backend/
│   └── krikbuzz-backend/
│       ├── src/
│       ├── pom.xml
│       └── Dockerfile
│
├── frontend/
│   ├── src/
│   ├── public/
│   ├── package.json
│   └── index.html
│
└── README.md
```

## ⚙️ Run Locally

### Backend

1. Open the backend project in Eclipse or IntelliJ.
2. Configure PostgreSQL database credentials.
3. Configure the required environment variables.
4. Run `KrikbuzzBackendApplication.java`.

Backend URL: `http://localhost:8080`

### Frontend

Open the frontend directory and run:

```bash
npm install
npm run dev
```

Frontend URL: `http://localhost:5173`

Configure `VITE_API_BASE_URL` and `VITE_WS_BASE_URL` for the appropriate environment.

## 🔐 Environment Variables

### Backend

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET`
- `JWT_EXPIRATION`
- `DDL_AUTO`
- `SHOW_SQL`

### Frontend

- `VITE_API_BASE_URL`
- `VITE_WS_BASE_URL`

Never commit passwords, JWT secrets or other credentials to GitHub.

## 🌐 Deployment

- Frontend hosted on Vercel.
- Backend hosted on Render using Docker.
- PostgreSQL database hosted on Neon.

## 👨‍💻 Developer

**Prathamesh Ajay Ghanbahadur**

GitHub: https://github.com/prathamesh220204
