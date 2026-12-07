
CREATE TABLE "Prod_Roles"
(
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE prod_user
(
    id UUID PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    hashed_password VARCHAR(255) NOT NULL,
    role_id UUID,
    created_at TIMESTAMP WITH TIME ZONE,
    updated_at TIMESTAMP WITH TIME ZONE,

    CONSTRAINT fk_user_role
        FOREIGN KEY (role_id)
            REFERENCES prod_roles(id)
);

CREATE INDEX idx_prod_user_role_id
    ON "Prod_User"(role_id);
