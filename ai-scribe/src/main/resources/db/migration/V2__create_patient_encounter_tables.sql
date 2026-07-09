CREATE TABLE encounter (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,

                           patient_id BIGINT NOT NULL,

                           provider_id BIGINT NOT NULL,

                           transcript TEXT,

                           soap_note TEXT,

                           created_at DATETIME NOT NULL,

                           CONSTRAINT fk_encounter_patient
                               FOREIGN KEY (patient_id)
                                   REFERENCES patient(id),

                           CONSTRAINT fk_encounter_provider
                               FOREIGN KEY (provider_id)
                                   REFERENCES provider(id)
);