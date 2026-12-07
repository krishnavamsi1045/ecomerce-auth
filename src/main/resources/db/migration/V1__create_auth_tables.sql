
CREATE TABLE "prod_roles"
(
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE "prod_user"
(
    id UUID PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    hashed_password VARCHAR(255) NOT NULL,
    role_id UUID,
    created_at TIMESTAMP WITH TIME ZONE,
    updated_at TIMESTAMP WITH TIME ZONE,

    CONSTRAINT fk_user_role
        FOREIGN KEY (role_id)
            REFERENCES "Prod_Roles"(id)
);

CREATE INDEX idx_prod_user_role_id
    ON "prod_user"(role_id);
