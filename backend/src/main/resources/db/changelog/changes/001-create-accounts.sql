--liquibase formatted sql

--changeset abondar:001-create-accounts

CREATE TABLE accounts
(
    id         UUID PRIMARY KEY,
    subject    UUID NOT NULL UNIQUE,
    first_name TEXT NOT NULL,
    last_name  TEXT NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

--rollback DROP TABLE accounts;
