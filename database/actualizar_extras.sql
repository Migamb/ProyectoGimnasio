USE gimnasio_db;

ALTER TABLE memberships
ADD COLUMN extras VARCHAR(100)
NOT NULL DEFAULT 'Ninguno';