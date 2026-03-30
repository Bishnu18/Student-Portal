# 🎓 Student Portal

> A full-stack Java Servlet web application for managing student records — with role-based access, secure authentication, and a modern dark UI.

---

## ✨ Live Pages Preview

| Page | Route | Description |
|------|-------|-------------|
| 🏠 Home | `index.html` | Landing page with portal entry points |
| 📝 Register | `register.html` → `/register` | 3-step student registration form |
| 🔐 Login | `login.html` → `/login` | Role-aware login (student / admin) |
| 👤 Profile | `/view` | Student's own profile view |
| 🔑 Forgot Password | `forgotPassword.html` → `/forgot` | Password reset via email lookup |
| 🛡️ Admin Dashboard | `/admin` | Full student table with update & delete |
| ✏️ Update Student | `/adminUpdate` → `/update` | Pre-filled update form |
| ⚠️ Error | `error.html` | Generic error page |
| 🚫 404 | `pageNotFound.html` | Page not found |

---

## 🗂️ Project Structure

```
Student Portal/
├── src/
│   └── main/
│       ├── java/portal/
│       │   ├── DBConnection.java            # MySQL connection utility
│       │   ├── RegistrationServlet.java     # POST /register
│       │   ├── LoginServlet.java            # POST /login
│       │   ├── ViewProfileServlet.java      # GET  /view
│       │   ├── ForgotPasswordServlet.java   # POST /forgot
│       │   ├── AdminPageServlet.java        # GET  /admin
│       │   ├── AdminUpdateFormServlet.java  # GET  /adminUpdate
│       │   ├── AdminDeleteServlet.java      # GET  /delete
│       │   └── UpdateServlet.java           # POST /update
│       └── webapp/
│           ├── WEB-INF/lib/
│           │   ├── mysql-connector-j-8.3.0.jar
│           │   └── servlet-api.jar
│           ├── index.html
│           ├── login.html
│           ├── register.html
│           ├── forgotPassword.html
│           ├── error.html
│           └── pageNotFound.html
└── build/
    └── classes/portal/        # Compiled .class files
```

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| **Language** | Java |
| **Backend** | Java Servlets (Jakarta EE) |
| **Frontend** | HTML5 + Tailwind CSS CDN |
| **Database** | MySQL 8 |
| **JDBC Driver** | `mysql-connector-j-8.3.0` |
| **Server** | Apache Tomcat |
| **IDE** | Eclipse (Dynamic Web Project) |
| **Version Control** | Git |

---

## 🗄️ Database Setup

**Database name:** `Student_portal`

**Table:** `users`

```sql
CREATE DATABASE Student_portal;

USE Student_portal;

CREATE TABLE users (
    sid      INT PRIMARY KEY,
    sname    VARCHAR(100),
    age      INT,
    phone    VARCHAR(15),
    marks    FLOAT,
    email    VARCHAR(100),
    password VARCHAR(100),
    role     VARCHAR(20)   -- 'user' or 'admin'
);
```

> **Tip:** To create an admin account, insert a row manually with `role = 'admin'`.

```sql
INSERT INTO users VALUES (1, 'Admin', 30, '9999999999', 100, 'admin@portal.com', 'admin123', 'admin');
```

---

## ⚙️ Configuration

Open `DBConnection.java` and update your credentials:

```java
con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/Student_portal",
    "root",      // ← your MySQL username
    "root"       // ← your MySQL password
);
```

---

## 🚀 How to Run

**Prerequisites:** JDK 8+, Apache Tomcat 9+, MySQL 8, Eclipse IDE

1. **Clone the repository**
   ```bash
   git clone <your-repo-url>
   ```

2. **Import into Eclipse**
   - `File → Import → Existing Projects into Workspace`
   - Select the `Student Portal` folder

3. **Add libraries** (if not already present in `WEB-INF/lib/`)
   - `mysql-connector-j-8.3.0.jar`
   - `servlet-api.jar`

4. **Set up the database**
   - Run the SQL script above in MySQL Workbench or CLI

5. **Run on Tomcat**
   - Right-click project → `Run As → Run on Server`
   - Choose Apache Tomcat
   - Open browser: `http://localhost:8080/Student_Portal/`

---

## 🔄 Application Flow

```
User visits index.html
        │
        ├──► Register (register.html)
        │         └── POST /register ──► Insert into DB ──► Success page
        │
        ├──► Student Login (login.html)
        │         └── POST /login ──► Check role
        │                   ├── role = 'user'  ──► GET /view  (profile page)
        │                   └── role = 'admin' ──► GET /admin (dashboard)
        │
        └──► Forgot Password (forgotPassword.html)
                  └── POST /forgot ──► Validate match ──► Update DB ──► Success / Mismatch page
```

```
Admin Dashboard (/admin)
        │
        ├──► GET /adminUpdate?sid=X ──► Pre-filled form ──► POST /update ──► Redirect /admin
        │
        └──► GET /delete?sid=X ──► Delete from DB ──► Redirect /admin
```

---

## 📡 Servlet Reference

### `DBConnection.java`
Utility class — provides a static `getConn()` method that returns a `Connection` to MySQL.

---

### `RegistrationServlet.java` — `POST /register`
Reads 7 form fields (`sid`, `sname`, `age`, `phone`, `marks`, `email`, `password`), inserts a new row into `users` with `role = 'user'`, and renders a styled success page. On any exception → redirects to `error.html`.

---

### `LoginServlet.java` — `POST /login`
Looks up user by `email` + `password`. On match, stores `sid` in session and redirects:
- `role = 'user'` → `/view`
- `role = 'admin'` → `/admin`

On no match or exception → `error.html`.

---

### `ViewProfileServlet.java` — `GET /view`
Reads `sid` from session, queries the `users` table, and renders the student's own profile with an Update button linking to `/adminUpdate?sid=X`.

---

### `ForgotPasswordServlet.java` — `POST /forgot`
Validates that `newPassword` equals `confirmPassword`. If mismatch → renders an inline error page with a Try Again link. If match → runs `UPDATE users SET password=? WHERE email=?` and renders a success page.

---

### `AdminPageServlet.java` — `GET /admin`
Queries all rows from `users` and renders a full HTML table with Update and Delete action buttons for each row.

---

### `AdminUpdateFormServlet.java` — `GET /adminUpdate`
Reads `sid` from query param, fetches that student's data, and renders a pre-filled editable form that POSTs to `/update`.

---

### `UpdateServlet.java` — `POST /update`
Reads all updated fields from the form and runs:
```sql
UPDATE users SET sname=?, age=?, phone=?, marks=?, email=?, password=? WHERE sid=?
```
Then redirects back to `/admin`.

---

### `AdminDeleteServlet.java` — `GET /delete`
Reads `sid` from query param and runs:
```sql
DELETE FROM users WHERE sid=?
```
Then redirects back to `/admin`.

---

## 🎨 UI Design System

All pages share a consistent **dark editorial** design language:

- **Background:** Deep `#0b0f1a` with animated glowing orbs and subtle grid texture
- **Typography:** `Syne` (display headings) + `DM Sans` (body text)
- **Animations:** Card entrance, staggered field reveals, icon spring pop, line grow, button sweep shimmer, scrolling ticker
- **Color per role:**

| Section | Accent |
|---------|--------|
| Home / Login | Blue → Indigo |
| Register / Success | Emerald → Teal |
| Forgot Password | Indigo → Violet |
| Error 500 | Red → Pink |
| 404 | Indigo → Blue (with RGB glitch) |
| Admin Dashboard | Yellow-lime accent |

---

## 🔐 Role-Based Access

| Role | After Login | Can Do |
|------|-------------|--------|
| `user` | Redirected to `/view` | View own profile, request update |
| `admin` | Redirected to `/admin` | View all students, update any, delete any |

> **Note:** Admin accounts must be created directly in the database. There is no public admin registration.

---

## ⚠️ Known Limitations & Improvement Ideas

- Passwords are stored in **plain text** — consider hashing with `BCrypt`
- No server-side session guard on `/admin` — any user who knows the URL can access it
- No input validation on the server side beyond basic parsing
- Consider using **JSP** or a templating engine instead of `PrintWriter` for HTML generation
- Add **CSRF protection** on form submissions
- Move DB credentials to a `config.properties` file or environment variables

---

## 👨‍💻 Author

Built as a Java Servlet learning project — demonstrating CRUD operations, session management, role-based routing, and JDBC connectivity with MySQL.

---

## 📄 License

This project is open for educational use.
