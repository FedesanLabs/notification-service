ALTER TABLE template_contents
    ADD COLUMN channel VARCHAR(50);

UPDATE template_contents
SET channel = 'EMAIL'
WHERE channel IS NULL;

ALTER TABLE template_contents
    MODIFY COLUMN channel VARCHAR(50) NOT NULL;