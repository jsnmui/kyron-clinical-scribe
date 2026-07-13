ALTER TABLE encounter
    ADD COLUMN subjective TEXT,
    ADD COLUMN objective TEXT,
    ADD COLUMN assessment TEXT,
    ADD COLUMN plan TEXT,
    ADD COLUMN updated_at TIMESTAMP;


ALTER TABLE encounter
DROP COLUMN soap_note;