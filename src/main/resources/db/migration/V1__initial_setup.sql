
CREATE TABLE users
(
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    name       VARCHAR(150),
    email      VARCHAR(150) UNIQUE NOT NULL,
    password   VARCHAR(255)        NOT NULL,
    role_id    BIGINT              NOT NULL,
    parent_id  BIGINT              NULL,
    coins      INT      DEFAULT 0,
    enabled    BOOLEAN  DEFAULT TRUE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_parent FOREIGN KEY (parent_id) REFERENCES users (id)
);


CREATE TABLE retailer_subuser_details
(
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id    BIGINT UNIQUE NOT NULL,
    form_data  JSON,
    status     VARCHAR(50) DEFAULT 'PENDING',
    updated_by BIGINT        NULL,
    updated_at DATETIME      NULL,
    CONSTRAINT fk_sub_user FOREIGN KEY (user_id) REFERENCES users (id),
    CONSTRAINT fk_updated_by FOREIGN KEY (updated_by) REFERENCES users (id)
);


CREATE TABLE coin_transaction
(
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    retailer_id BIGINT      NOT NULL,
    amount      INT         NOT NULL,
    type        VARCHAR(20) NOT NULL,
    reference   VARCHAR(255),
    created_by  BIGINT      NOT NULL,
    created_at  DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_ret FOREIGN KEY (retailer_id) REFERENCES users (id),
    CONSTRAINT fk_created_by FOREIGN KEY (created_by) REFERENCES users (id)
);