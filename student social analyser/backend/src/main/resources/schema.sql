CREATE TABLE IF NOT EXISTS students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    created_at DATETIME NOT NULL
);

CREATE TABLE IF NOT EXISTS problems (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(160) NOT NULL,
    difficulty VARCHAR(10) NOT NULL,
    created_at DATETIME NOT NULL
);

CREATE TABLE IF NOT EXISTS submissions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    problem_id BIGINT NOT NULL,
    status VARCHAR(20) NOT NULL,
    submitted_at DATETIME NOT NULL,
    CONSTRAINT fk_submission_student FOREIGN KEY (student_id) REFERENCES students(id),
    CONSTRAINT fk_submission_problem FOREIGN KEY (problem_id) REFERENCES problems(id)
);

CREATE TABLE IF NOT EXISTS contests (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(160) NOT NULL,
    contest_date DATE NOT NULL
);

CREATE TABLE IF NOT EXISTS contest_participations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    contest_id BIGINT NOT NULL,
    participated_at DATETIME NOT NULL,
    CONSTRAINT fk_contest_participant_student FOREIGN KEY (student_id) REFERENCES students(id),
    CONSTRAINT fk_contest_participant_contest FOREIGN KEY (contest_id) REFERENCES contests(id)
);

CREATE TABLE IF NOT EXISTS engagement_scores (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL UNIQUE,
    total_score INT NOT NULL,
    risk_level VARCHAR(20) NOT NULL,
    last_calculated_at DATETIME NOT NULL,
    CONSTRAINT fk_engagement_student FOREIGN KEY (student_id) REFERENCES students(id)
);
