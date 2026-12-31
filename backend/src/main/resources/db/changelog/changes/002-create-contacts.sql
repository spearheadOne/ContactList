--liquibase formatted sql

--changeset abondar:002-create-contacts

CREATE TABLE contacts
(
    id           UUID PRIMARY KEY,
    account_id   UUID NOT NULL REFERENCES accounts(id) ON DELETE CASCADE,
    first_name   TEXT NOT NULL,
    last_name    TEXT NOT NULL DEFAULT '',
    dialing_code TEXT NOT NULL,
    phone_number TEXT NOT NULL,
    picture_url  TEXT,
    favorite     BOOLEAN NOT NULL DEFAULT FALSE,
    created_at   TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at   TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX contacts_account_id_idx ON contacts (account_id);

--rollback DROP TABLE contacts;
--rollback DROP INDEX  contacts_account_id_idx;
