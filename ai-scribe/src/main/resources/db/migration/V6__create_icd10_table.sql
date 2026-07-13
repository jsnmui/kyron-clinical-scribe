CREATE TABLE icd10_code (
                            id BIGSERIAL PRIMARY KEY,

                            code VARCHAR(20) NOT NULL,

                            description TEXT NOT NULL
);