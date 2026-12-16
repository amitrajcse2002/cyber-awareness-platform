# CyberShield VTU — Full Project Guide (Hinglish Mein)

Ye document aapko pura project **easy Hinglish** mein samjhane ke liye banaya gaya hai — taaki aap apne **teammates, faculty guide, ya viva examiner** ko bina kisi confusion ke architecture, technology stack, aur working flow explain kar sakein.

---

## 1. Project Kya Hai? (30-Second Intro)

- **Project Name:** CyberShield VTU (*Cyber Security Awareness Platform*)
- **College & Topic:** HKBK College of Engineering, Bengaluru — VTU Community / Societal Project (**Topic No. 19**)
- **Main Goal:** Students aur aam public ko 3 sabse common online scams se bachana aur unhe educate karna:
  1. **Phishing Links & Fake Banking/KYC SMS**
  2. **Digital Arrest Scams** (fake police/CBI/TRAI/Customs video call threats)
  3. **Malicious Mobile Apps & `.apk` / Screen-Sharing Traps** (WhatsApp `.apk`, AnyDesk/TeamViewer)
- **Important Safety Point:** Hamara checker **educational indicator** hai. Ye kabhi bhi user ke diye hue link ko open/visit nahi karta, aur na hi user ke personal messages, OTPs ya PINs database mein store karta hai.

---

## 2. Technology Stack (Kya Use Hua Hai aur Kyun?)

Project 3 main layers mein bana hai:

| Layer | Technology Used | Kya Kaam Karta Hai | Kahan Hosted Hai |
| :--- | :--- | :--- | :--- |
| **Frontend (UI)** | **React 18 + Vite** (`react-router-dom`, `lucide-react`, Custom Responsive CSS) | User ko mobile-friendly pages dikhata hai (Home, Learn, URL Checker, Message Checker, Quiz, Survey, Admin). | **Vercel** (`frontend/vercel.json`) |
| **Backend (API & Logic)** | **Java 21 + Spring Boot 3.3.5** (`Spring Web`, `Spring Data JPA`, `Validation`, `Spring Security`) | REST APIs serve karta hai, 18 rules run karta hai, quiz grade karta hai, aur Admin stats calculate karta hai. | **Render** (`backend/Dockerfile`) |
| **Database** | **PostgreSQL 16** (Local dev mein **H2** PostgreSQL-mode fallback) | Lessons, survey questions/responses, quiz questions/results, scan metadata aur admin user store karta hai. | **Neon** (Cloud Serverless Postgres) |

---

## 3. Full System Architecture Flow (End-to-End Kaise Kaam Karta Hai)

Jab koi user apne **phone ya laptop** par website kholta hai, request is tarah flow hoti hai:

```text
User (Mobile / Desktop Browser)
        │
        ▼
[1] React Frontend (Vercel)
    - Vite se build static SPA (frontend/src/api/client.js)
    - API calls bhejta hai: VITE_API_BASE_URL (/api/...)
        │  (HTTPS + JSON)
        ▼
[2] Spring Security + CORS Filter (Render - SecurityConfig.java)
    - Check karta hai request allowed origin (*.vercel.app / localhost) se aa rahi hai ya nahi
    - Public routes (/api/awareness, /api/analyze/**, /api/quiz/**, /api/survey/**) open hain
    - Admin route (/api/admin/**) ke liye HTTP Basic Auth + BCrypt password verify hota hai
        │
        ▼
[3] Spring Boot Controllers (controller/)
    - Input validate karte hain (@Valid - empty ya too-long input par 400 Bad Request)
        │
        ▼
[4] Services & Rule Engines (service/ & rule/)
    - UrlRuleEngine (11 lexical rules) / MessageRuleEngine (7 pattern rules)
    - QuizService / SurveyService / AdminStatisticsService
        │
        ▼
[5] Spring Data JPA Repositories (repository/)
    - Parameterized SQL queries ke through database se baat karte hain
        │
        ▼
[6] Neon PostgreSQL Database (7 Tables)
    - Data save/fetch karke wapas JSON response React UI ko bheja jata hai
```

---

## 4. Working Flow — Har Module Step-by-Step Kaise Kaam Karta Hai

### A. Startup & Auto-Seeding (`DataInitializer.java`)
Jaise hi Spring Boot backend start hota hai, `DataInitializer` check karta hai ki tables empty hain ya nahi. Agar empty hain toh automatically seed kar deta hai:
- **10 Awareness Lessons** (`PHISHING`, `DIGITAL_ARREST`, `MALICIOUS_APPS`)
- **12 Survey Questions** (Proposal Section 7.2 ke hisaab se)
- **10 Quiz Questions** (har question mein explanation ke saath)
- **1 Admin Account** (`admin` — password BCrypt hash hokar `admin_users` table mein save hota hai)

### B. Learning Modules (`LearnPage.jsx` → `GET /api/awareness`)
1. User **Learn** page par jaata hai aur category select karta hai (`ALL`, `PHISHING`, `DIGITAL_ARREST`, `MALICIOUS_APPS`).
2. Frontend `GET /api/awareness?category=...` call karta hai.
3. Backend database se lessons fetch karke har lesson ke **Warning Signs (Red Flags)**, **What You Should Do**, aur **Official CERT-In / 1930 reference links** UI par card format mein dikhata hai.

### C. Rule-Based URL Checker (`UrlCheckerPage.jsx` → `POST /api/analyze/url`)
1. User koi URL paste karta hai (ya viva mein quick demo ke liye sample chip button dabata hai, jaise *"Fake IP + KYC Link"*).
2. `AnalysisController` → `AnalysisService.analyzeUrl()` → `UrlRuleEngine.evaluate()` run hota hai.
3. **Pure Lexical Inspection (11 Rules — `URL-01` se `URL-11`):**
   - `URL-01` (+25): Domain ki jagah raw IP address (`192.168.1.45`)
   - `URL-02` (+10): Bahut lamba URL (> 75 characters)
   - `URL-03` (+25): `@` symbol trick (browser `@` ke baad wale host par le jaata hai)
   - `URL-04` (+10): URL shortener (`bit.ly`, `tinyurl.com`, etc.)
   - `URL-05` (+20): Punycode prefix (`xn--`) homograph attack ke liye
   - `URL-06` (+10): Zyada subdomains (3+ dots in host)
   - `URL-07` (+15): High-risk TLD extensions (`.xyz`, `.top`, `.tk`, `.click`, etc.)
   - `URL-08` (+30): Direct `.apk` download link
   - `URL-09` (+15): Sensitive / brand keywords (`kyc`, `verify`, `sbi`, `upi`, `aadhaar`, `challan`, etc.)
   - `URL-10` (+15): Insecure `http://` + sensitive keywords
   - `URL-11` (+10): Heavy percent-encoding (`%XX%XX%XX`)
4. Score ko **100 par cap** kiya jaata hai aur Risk Band assign hota hai:
   - **`0 – 19`:** Low indicator score (*"not proof of safety"*)
   - **`20 – 49`:** Medium indicator score (*"verify independently"*)
   - **`50 – 100`:** High indicator score (*"do not click or transfer funds"*)
5. **Privacy Guard:** `scan_history` table mein sirf `input_type='URL'`, `score`, `risk_level`, aur `matched_rule_count` save hota hai — **user ka dala hua URL kabhi save nahi hota**.

### D. Suspicious Message & Call-Script Checker (`MessageCheckerPage.jsx` → `POST /api/analyze/message`)
1. User koi suspicious SMS, WhatsApp text, ya scam call script paste karta hai.
2. `MessageRuleEngine.evaluate()` **7 Pattern Rules (`MSG-01` se `MSG-07`)** check karta hai:
   - `MSG-01` (+30): OTP, PIN, CVV, MPIN, ya password maangna
   - `MSG-02` (+35): **Digital Arrest** keywords (`CBI`, `NCB`, `TRAI`, `customs`, `parcel seized`, `money laundering`, `Skype/video call`, `digital arrest`)
   - `MSG-03` (+30): `.apk` sideloading, `unknown sources`, ya remote apps (`AnyDesk`, `TeamViewer`, `QuickSupport`)
   - `MSG-04` (+15): Urgency / dhamki (`account blocked`, `KYC expired`, `within 2 hours`, `electricity disconnected`)
   - `MSG-05` (+10): Fake prize, lottery, cashback, ya refund lure
   - `MSG-06` (+20): Secrecy demand (`do not tell family`) ya immediate transfer pressure
   - `MSG-07` (+10): Message ke andar embedded link
3. Result card mein exact matched rules, points, safety advice (including **1930** helpline), aur disclaimer dikhaya jaata hai. Raw message text DB mein save **nahi** hota.

### E. Pre / Post Awareness Quiz (`QuizPage.jsx` → `GET /api/quiz`, `POST /api/quiz/submit`)
1. `GET /api/quiz` frontend ko **10 questions** bhejta hai — **correct answers chhupa kar** (taaki inspect element se cheating na ho sake).
2. User phase select karta hai: **`BASELINE`** (session se pehle) ya **`POST_SESSION`** (awareness session ke baad).
3. Submit karne par `QuizService` backend par answers grade karta hai, score `quiz_results` table mein phase ke saath save karta hai, aur har question ka correct answer + explanation UI par dikhata hai.

### F. Anonymous Community Survey (`SurveyPage.jsx` → `GET /api/survey/questions`, `POST /api/survey`)
1. User **12 multiple-choice questions** fill karta hai (`BASELINE` ya `POST_SESSION` phase mein).
2. Backend har submission ke liye ek random UUID (`submission_batch_id`) banata hai aur `survey_responses` mein save karta hai — **koi naam, mobile number, ya personal ID store nahi hota**.

### G. Admin Analytics Dashboard (`AdminPage.jsx` → `GET /api/admin/statistics`)
1. Ye page **HTTP Basic Authentication** se protected hai (`SecurityConfig.java`).
2. Jab admin login karta hai, backend PostgreSQL se aggregate data nikal kar dikhata hai:
   - Total Baseline vs. Post-Session survey respondents
   - Total Quiz attempts & **Baseline Avg % vs. Post-Session Avg %** (learning improvement dikhane ke liye)
   - Total URL checks, Message checks & Low/Medium/High risk distribution
   - Har survey question ke option-wise counts

---

## 5. Database Design (7 Tables in `database/schema.sql`)

1. **`awareness_content`** — Learning articles, red flags JSON, prevention steps JSON, official source URL.
2. **`survey_questions`** — 12 active survey questions aur unke MCQ options.
3. **`survey_responses`** — Anonymous answers, `survey_phase` (`BASELINE`/`POST_SESSION`), `submission_batch_id`.
4. **`quiz_questions`** — 10 quiz questions, options, `correct_option`, `explanation`.
5. **`quiz_results`** — `score`, `total_questions`, `quiz_phase`, `created_at`.
6. **`scan_history`** — Sirf `input_type`, `score`, `risk_level`, `matched_rule_count` (no raw text).
7. **`admin_users`** — `username`, BCrypt `password_hash`, `role`.

---

## 6. Testing & Verification (Proof of Quality)

Backend mein **46 automated tests** (`mvn test`) likhe aur pass kiye gaye hain:
- **`UrlRuleEngineTest` (21 tests):** 20 synthetic URLs (safe bank/govt URLs + phishing URLs) + 100-score cap check.
- **`MessageRuleEngineTest` (21 tests):** 20 synthetic messages (normal college messages, false-positive edge cases, OTP, Digital Arrest, AnyDesk/APK scams) + coercion check.
- **`ApiIntegrationTest` (4 tests):** Awareness API, URL validation (400 vs 200), Quiz + Survey + Admin 401/200 auth flow, aur Vercel CORS preflight check.

---

## 7. Viva / Demo Mein Puche Jaane Wale Common Questions (Quick Answers)

- **Q1: Kya aapka URL checker link ko open karke check karta hai?**
  - *Answer:* "Nahi sir/ma'am, safety ke liye backend kabhi bhi submitted URL ko open, resolve, ya fetch nahi karta. Ye pure lexical/structural rules (IP host, `@`, `xn--`, shorteners, risky TLDs, `.apk`, keywords) par score calculate karta hai."
- **Q2: Aapne ML ki jagah rule-based engine kyun use kiya?**
  - *Answer:* "Rule-based engine transparent aur explainable hai — aam user ko clear samajh aata hai ki exact kaunsa red flag mila (jaise OTP request ya IP host). Saath hi, ye architecture future mein ML model (jaise LegitPhish dataset) plug karne ke liye ready hai."
- **Q3: User ka personal message ya URL database mein save hota hai kya?**
  - *Answer:* "Nahi, privacy ke liye `scan_history` table sirf aggregate score aur risk level store karta hai; raw URL ya message text kahin persist nahi hota."
- **Q4: Pre- aur Post-awareness improvement kaise prove karte ho?**
  - *Answer:* "Quiz aur Survey dono mein `BASELINE` aur `POST_SESSION` phase tag hota hai. Admin Dashboard dono phases ka average quiz score aur survey breakdown side-by-side compare karke dikhata hai."
- **Q5: Free hosting mein Render thodi der baad slow kyun respond karta hai?**
  - *Answer:* "Render ka free tier 15 minutes inactivity ke baad sleep ho jaata hai, isliye pehli request par ~50 seconds wake-up lagta hai. Demo se 2 minute pehle `/api/health` open karne se server active rehta hai."
