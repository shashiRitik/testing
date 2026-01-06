-- Step 1: Drop old table if exists (optional)
DROP TABLE IF EXISTS retailer_subuser_details;

-- Step 2: Create new sub_users table
CREATE TABLE sub_users (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,

                           retailer_id BIGINT NOT NULL,
                           user_type VARCHAR(20) NOT NULL,
                           applied_by BIGINT NULL,

                           name VARCHAR(150),
                           father_name VARCHAR(150),
                           dob VARCHAR(50),
                           email VARCHAR(150),
                           mobile_no VARCHAR(50),
                           aadhaar_no VARCHAR(50),
                           address TEXT,
                           gender VARCHAR(20),

                           parent_aadhaar VARCHAR(50),
                           selected_parent VARCHAR(150),
                           parent_name VARCHAR(150),

                           status VARCHAR(50) DEFAULT 'IN_PROGRESS',

                           ack_url VARCHAR(500),
                           slip_url VARCHAR(500),

                           remarks TEXT,

                           proofs JSON NULL,
                           fingerprints JSON NULL,

                           created_on DATETIME DEFAULT CURRENT_TIMESTAMP,

                           CONSTRAINT fk_subuser_retailer FOREIGN KEY (retailer_id) REFERENCES users(id),
                           CONSTRAINT fk_subuser_applied_by FOREIGN KEY (applied_by) REFERENCES users(id)
);

-- Step 3: Indexes for faster searching
CREATE INDEX idx_subuser_retailer ON sub_users(retailer_id);
CREATE INDEX idx_subuser_type ON sub_users(user_type);
CREATE INDEX idx_subuser_status ON sub_users(status);
