CREATE SEQUENCE IF NOT EXISTS customer_seq START WITH 1 INCREMENT BY 50;

CREATE SEQUENCE IF NOT EXISTS package_seq START WITH 1 INCREMENT BY 50;

CREATE SEQUENCE IF NOT EXISTS payment_seq START WITH 1 INCREMENT BY 50;

CREATE TABLE customer
(
    id         BIGINT NOT NULL,
    first_name VARCHAR(255),
    last_name  VARCHAR(255),
    CONSTRAINT pk_customer PRIMARY KEY (id)
);

CREATE TABLE package
(
    id          BIGINT           NOT NULL,
    name        VARCHAR(255),
    description VARCHAR(255),
    currency    VARCHAR(255),
    price       DOUBLE PRECISION NOT NULL,
    CONSTRAINT pk_package PRIMARY KEY (id)
);

CREATE TABLE payment
(
    id          BIGINT           NOT NULL,
    currency    VARCHAR(255),
    amount      DOUBLE PRECISION NOT NULL,
    created_at  TIMESTAMP WITHOUT TIME ZONE DEFAULT NOW(),
    customer_id BIGINT,
    CONSTRAINT pk_payment PRIMARY KEY (id)
);

CREATE TABLE payment_packages
(
    payment_id  BIGINT NOT NULL,
    packages_id BIGINT NOT NULL,
    CONSTRAINT pk_payment_packages PRIMARY KEY (payment_id, packages_id)
);

ALTER TABLE payment_packages
    ADD CONSTRAINT uc_payment_packages_packages UNIQUE (packages_id);

ALTER TABLE payment
    ADD CONSTRAINT FK_PAYMENT_ON_CUSTOMER FOREIGN KEY (customer_id) REFERENCES customer (id);

ALTER TABLE payment_packages
    ADD CONSTRAINT fk_paypac_on_package FOREIGN KEY (packages_id) REFERENCES package (id);

ALTER TABLE payment_packages
    ADD CONSTRAINT fk_paypac_on_payment FOREIGN KEY (payment_id) REFERENCES payment (id);