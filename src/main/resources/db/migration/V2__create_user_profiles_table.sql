CREATE TABLE tbl_user_profiles (

    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    user_id UUID NOT NULL UNIQUE,

    date_of_birth DATE NOT NULL,

    address_line1 VARCHAR(200),

    address_line2 VARCHAR(200),

    city VARCHAR(100),

    state VARCHAR(100),

    country VARCHAR(60),

    postal_code VARCHAR(20),

    status CHAR(1) DEFAULT 'Y',

    kyc_status VARCHAR(20) NOT NULL DEFAULT 'PENDING',

    CONSTRAINT fk_user_profile_user
        FOREIGN KEY (user_id)
        REFERENCES tbl_users(id)
        ON DELETE CASCADE
);