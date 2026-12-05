# Cyber Security Awareness Platform (VTU Topic 19)

Web-based educational awareness platform for **Phishing**, **Digital Arrest Scams**, and **Malicious Applications**, built with **React (Vite)**, **Java 21 + Spring Boot 3**, and **PostgreSQL**.

## Project Structure

- `database/`
  - `schema.sql` — PostgreSQL schema (`awareness_content`, `survey_questions`, `survey_responses`, `quiz_questions`, `quiz_results`, `scan_history`, `admin_users`)
  - `seed.sql` — Sample awareness SQL inserts
- `backend/` — Java 21 Spring Boot REST API + deterministic URL/Message rule engines + JUnit 5 test suite
- `frontend/` — React 18 + Vite responsive UI

## Quick Start

### 1. Run Backend (Spring Boot)

**Option A — Default local demo mode (H2 in PostgreSQL compatibility mode, zero setup):**
```powershell
cd backend
mvn spring-boot:run
```

**Option B — PostgreSQL 16 mode (for full PostgreSQL integration):**
1. Create a database named `cyber_awareness` and run `database/schema.sql`.
2. Start the backend with the `postgres` profile:
```powershell
cd backend
$env:DB_USER="postgres"; $env:DB_PASSWORD="your_password"
mvn spring-boot:run "-Dspring-boot.run.profiles=postgres"
```

> **Tip for 4 GB RAM laptops:** Pass `-Dspring-boot.run.jvmArguments="-Xmx512m"` to keep memory usage low.

Backend runs on `http://localhost:8080` and automatically seeds:
- 10 awareness resources (`PHISHING`, `DIGITAL_ARREST`, `MALICIOUS_APPS`)
- 12 survey questions (matching Proposal Section 7.2)
- 10 quiz questions
- Demo admin account: `admin` / `Admin@123` (used only for `/api/admin/statistics`)

### 2. Run Frontend (React + Vite)

```powershell
cd frontend
npm install
npm run dev
```

Frontend runs on `http://localhost:5173` and proxies `/api/*` requests to `http://localhost:8080`.

### 3. Run Backend Automated Tests (45 tests including 20 URL + 20 Message synthetic cases)

```powershell
cd backend
mvn test
```

## Privacy & Safety Boundaries

- **URL Checker** performs lexical/structural analysis only—it never fetches, resolves, or executes submitted URLs.
- **Message Checker** runs deterministic pattern matching and never stores raw message text or URLs in `scan_history`.
- **Survey & Quiz** collect anonymous responses only (do not enter real OTPs, PINs, passwords, or Aadhaar/bank numbers).
