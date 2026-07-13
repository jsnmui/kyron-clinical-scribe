CREATE TABLE provider (
                          id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          username VARCHAR(100) NOT NULL UNIQUE,
                          password VARCHAR(255) NOT NULL,
                          role VARCHAR(20) NOT NULL,
                          active BOOLEAN DEFAULT TRUE
);

CREATE TABLE patient (
                         id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         first_name VARCHAR(100) NOT NULL,
                         last_name VARCHAR(100) NOT NULL,
                         dob DATE NOT NULL
);