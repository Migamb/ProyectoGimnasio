-- ============================================================
--  Gimnasio Database
--  Run this script once in MySQL to set up the schema.
-- ============================================================

CREATE DATABASE IF NOT EXISTS gimnasio_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE gimnasio_db;

-- ------------------------------------------------------------
--  customers
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS customers (
    id           INT          AUTO_INCREMENT PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    last_name    VARCHAR(100) NOT NULL,
    dni          VARCHAR(8)   NOT NULL UNIQUE,
    phone_number VARCHAR(9)   NOT NULL UNIQUE
);

-- ------------------------------------------------------------
--  memberships  (one per customer at most)
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS memberships (
    id             INT            AUTO_INCREMENT PRIMARY KEY,
    customer_id    INT            NOT NULL UNIQUE,
    type           VARCHAR(50)    NOT NULL,
    start_date     DATE           NOT NULL,
    duration_days  INT            NOT NULL,
    cost           DECIMAL(10,2)  NOT NULL,
    extras         VARCHAR(100)   NOT NULL DEFAULT 'Ninguno',
    FOREIGN KEY (customer_id) REFERENCES customers(id) ON DELETE CASCADE
);

-- ------------------------------------------------------------
--  payments  (one per membership)
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS payments (
    id              INT            AUTO_INCREMENT PRIMARY KEY,
    membership_id   INT            NOT NULL UNIQUE,
    amount          DECIMAL(10,2)  NOT NULL,
    payment_method  VARCHAR(50)    NOT NULL,
    status          VARCHAR(20)    NOT NULL DEFAULT 'Paid',
    FOREIGN KEY (membership_id) REFERENCES memberships(id) ON DELETE CASCADE
);
