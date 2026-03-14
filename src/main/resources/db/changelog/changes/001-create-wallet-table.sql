CREATE TABLE wallet (
                        id UUID PRIMARY KEY,
                        balance BIGINT NOT NULL DEFAULT 0
);

INSERT INTO wallet (id, balance)
VALUES ('123e4567-e89b-12d3-a456-426614174000', 0);