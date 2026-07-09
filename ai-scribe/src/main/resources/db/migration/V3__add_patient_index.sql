CREATE INDEX idx_patient_name_dob
    ON patient(first_name, last_name, dob);