CREATE TABLE note_template (

                               id BIGINT AUTO_INCREMENT PRIMARY KEY,

                               name VARCHAR(255) NOT NULL,

                               prompt TEXT NOT NULL,

                               active BOOLEAN NOT NULL DEFAULT TRUE,

                               created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP

);


INSERT INTO note_template
(name, prompt, active)
VALUES
    (
        'Orthopedic Follow-up',
        'Focus on musculoskeletal symptoms, imaging, mobility, and treatment response.',
        TRUE
    );


INSERT INTO note_template
(name, prompt, active)
VALUES
    (
        'Urgent Care',
        'Focus on acute symptoms, severity, red flags, and immediate treatment.',
        TRUE
    );


INSERT INTO note_template
(name, prompt, active)
VALUES
    (
        'New Patient Evaluation',
        'Focus on comprehensive history, medications, assessment, and long-term planning.',
        TRUE
    );