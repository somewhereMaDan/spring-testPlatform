-- USERS
CREATE TABLE users
(
    id         BIGSERIAL PRIMARY KEY,
    name       VARCHAR(255),
    email      VARCHAR(255) UNIQUE NOT NULL,
    password   VARCHAR(255)        NOT NULL,
    role       VARCHAR(20) NOT NULL CHECK (role IN ('ADMIN', 'USER')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ONLINE TEST
CREATE TABLE online_test
(
    ot_id               BIGSERIAL PRIMARY KEY,
    ot_title            VARCHAR(255),
    ot_description      TEXT,
    ot_total_questions  INTEGER,
    ot_duration_minutes INTEGER,
    ot_created_by       BIGINT,
    ot_created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_online_test_user
        FOREIGN KEY (ot_created_by) REFERENCES users (id)
);

-- QUESTION BANK
CREATE TABLE question_bank
(
    qb_id         BIGSERIAL PRIMARY KEY,
    qb_title      VARCHAR(255),
    qb_created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    qb_test_id    BIGINT,

    CONSTRAINT fk_question_test
        FOREIGN KEY (qb_test_id) REFERENCES online_test (ot_id)
);

-- QUESTION OPTIONS
CREATE TABLE question_options
(
    qo_id          BIGSERIAL PRIMARY KEY,
    qo_text        VARCHAR(255),
    qo_is_correct  BOOLEAN   DEFAULT FALSE,
    qo_created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    qo_question_id BIGINT,

    CONSTRAINT fk_option_question
        FOREIGN KEY (qo_question_id) REFERENCES question_bank (qb_id)
);

-- TEST ATTEMPT
CREATE TABLE test_attempt
(
    ta_id             BIGSERIAL PRIMARY KEY,
    ta_user_id        BIGINT,
    ta_test_id        BIGINT,
    ta_attempt_number INTEGER,
    ta_status         VARCHAR(30) CHECK (ta_status IN (
                                                       'NOT_STARTED', 'IN_PROGRESS', 'SUBMITTED', 'AUTO_SUBMITTED', 'EXPIRED'
        )),
    ta_total_questions  INTEGER,
    ta_correct_answers  INTEGER,
    ta_score            INTEGER,
    ta_passed           BOOLEAN,
    ta_created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_attempt_user
        FOREIGN KEY (ta_user_id) REFERENCES users (id),
    CONSTRAINT fk_attempt_test
        FOREIGN KEY (ta_test_id) REFERENCES online_test (ot_id)
);

-- TEST ATTEMPT DETAILS
CREATE TABLE test_attempt_details
(
    tad_id                 BIGSERIAL PRIMARY KEY,
    tad_attempt_id         BIGINT,
    tad_question_id        BIGINT,
    tad_selected_option_id BIGINT,

    CONSTRAINT fk_tad_attempt
        FOREIGN KEY (tad_attempt_id) REFERENCES test_attempt (ta_id),
    CONSTRAINT fk_tad_question
        FOREIGN KEY (tad_question_id) REFERENCES question_bank (qb_id),
    CONSTRAINT fk_tad_option
        FOREIGN KEY (tad_selected_option_id) REFERENCES question_options (qo_id)
);

-- INDEXES
CREATE INDEX idx_qb_test_id ON question_bank (qb_test_id);
CREATE INDEX idx_qo_question_id ON question_options (qo_question_id);
CREATE INDEX idx_ta_user_id ON test_attempt (ta_user_id);
CREATE INDEX idx_ta_test_id ON test_attempt (ta_test_id);
CREATE INDEX idx_tad_attempt_id ON test_attempt_details (tad_attempt_id);