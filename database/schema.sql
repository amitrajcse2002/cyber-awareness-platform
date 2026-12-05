-- VTU Community / Societal Project (Topic 19)
-- Cyber Security Awareness Platform - PostgreSQL Schema

CREATE TABLE IF NOT EXISTS awareness_content (
    content_id BIGSERIAL PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    category VARCHAR(50) NOT NULL, -- PHISHING, DIGITAL_ARREST, MALICIOUS_APPS
    summary VARCHAR(500) NOT NULL,
    body TEXT NOT NULL,
    red_flags_json TEXT NOT NULL,
    prevention_steps_json TEXT NOT NULL,
    source_url VARCHAR(500),
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS survey_questions (
    question_id BIGSERIAL PRIMARY KEY,
    question_text VARCHAR(500) NOT NULL,
    question_type VARCHAR(50) NOT NULL, -- SINGLE_CHOICE
    options_json TEXT NOT NULL,
    display_order INTEGER NOT NULL DEFAULT 1,
    active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS survey_responses (
    response_id BIGSERIAL PRIMARY KEY,
    question_id BIGINT NOT NULL REFERENCES survey_questions(question_id) ON DELETE CASCADE,
    answer_code VARCHAR(100) NOT NULL,
    survey_phase VARCHAR(30) NOT NULL DEFAULT 'BASELINE', -- BASELINE or POST_SESSION
    submission_batch_id VARCHAR(64),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS quiz_questions (
    question_id BIGSERIAL PRIMARY KEY,
    category VARCHAR(50) NOT NULL, -- PHISHING, DIGITAL_ARREST, MALICIOUS_APPS, REPORTING
    question_text VARCHAR(500) NOT NULL,
    options_json TEXT NOT NULL,
    correct_option VARCHAR(10) NOT NULL, -- A, B, C, D
    explanation VARCHAR(600) NOT NULL,
    display_order INTEGER NOT NULL DEFAULT 1,
    active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS quiz_results (
    result_id BIGSERIAL PRIMARY KEY,
    score INTEGER NOT NULL,
    total_questions INTEGER NOT NULL,
    quiz_phase VARCHAR(30) NOT NULL DEFAULT 'BASELINE', -- BASELINE or POST_SESSION
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Stores only aggregate metadata (never stores raw URLs, messages, OTPs, or personal text)
CREATE TABLE IF NOT EXISTS scan_history (
    scan_id BIGSERIAL PRIMARY KEY,
    input_type VARCHAR(20) NOT NULL, -- URL or MESSAGE
    score INTEGER NOT NULL,
    risk_level VARCHAR(20) NOT NULL, -- LOW, MEDIUM, HIGH
    matched_rule_count INTEGER NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS admin_users (
    admin_id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL DEFAULT 'ROLE_ADMIN',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_survey_responses_phase ON survey_responses(survey_phase);
CREATE INDEX IF NOT EXISTS idx_survey_responses_question ON survey_responses(question_id);
CREATE INDEX IF NOT EXISTS idx_quiz_results_phase ON quiz_results(quiz_phase);
CREATE INDEX IF NOT EXISTS idx_scan_history_type ON scan_history(input_type);
