CREATE TABLE category
(
    id   BIGINT NOT NULL,
    name VARCHAR(255),
    CONSTRAINT pk_category PRIMARY KEY (id)
);

CREATE TABLE category_packages
(
    category_id BIGINT NOT NULL,
    packages_id BIGINT NOT NULL
);

CREATE TABLE store
(
    id          BIGINT NOT NULL,
    name        VARCHAR(255),
    description VARCHAR(255),
    avatar_url  VARCHAR(255),
    CONSTRAINT pk_store PRIMARY KEY (id)
);

CREATE TABLE store_categories
(
    store_id      BIGINT NOT NULL,
    categories_id BIGINT NOT NULL
);

CREATE TABLE store_packages
(
    store_id    BIGINT NOT NULL,
    packages_id BIGINT NOT NULL
);

ALTER TABLE package
    ADD category_id BIGINT;

ALTER TABLE category_packages
    ADD CONSTRAINT uc_category_packages_packages UNIQUE (packages_id);

ALTER TABLE store_categories
    ADD CONSTRAINT uc_store_categories_categories UNIQUE (categories_id);

ALTER TABLE store_packages
    ADD CONSTRAINT uc_store_packages_packages UNIQUE (packages_id);

ALTER TABLE package
    ADD CONSTRAINT FK_PACKAGE_ON_CATEGORY FOREIGN KEY (category_id) REFERENCES category (id);

ALTER TABLE category_packages
    ADD CONSTRAINT fk_catpac_on_category FOREIGN KEY (category_id) REFERENCES category (id);

ALTER TABLE category_packages
    ADD CONSTRAINT fk_catpac_on_package FOREIGN KEY (packages_id) REFERENCES package (id);

ALTER TABLE store_categories
    ADD CONSTRAINT fk_stocat_on_category FOREIGN KEY (categories_id) REFERENCES category (id);

ALTER TABLE store_categories
    ADD CONSTRAINT fk_stocat_on_store FOREIGN KEY (store_id) REFERENCES store (id);

ALTER TABLE store_packages
    ADD CONSTRAINT fk_stopac_on_package FOREIGN KEY (packages_id) REFERENCES package (id);

ALTER TABLE store_packages
    ADD CONSTRAINT fk_stopac_on_store FOREIGN KEY (store_id) REFERENCES store (id);