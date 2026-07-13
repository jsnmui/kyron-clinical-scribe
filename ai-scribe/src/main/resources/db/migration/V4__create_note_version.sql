CREATE TABLE note_version (
                              id BIGSERIAL PRIMARY KEY,

                              encounter_id BIGINT NOT NULL,

                              version_number INT NOT NULL,

                              soap_note TEXT NOT NULL,

                              saved_by BIGINT NOT NULL,

                              created_at TIMESTAMP NOT NULL,

                              CONSTRAINT fk_note_version_encounter
                                  FOREIGN KEY (encounter_id)
                                      REFERENCES encounter(id),

                              CONSTRAINT fk_note_version_provider
                                  FOREIGN KEY (saved_by)
                                      REFERENCES provider(id)
);