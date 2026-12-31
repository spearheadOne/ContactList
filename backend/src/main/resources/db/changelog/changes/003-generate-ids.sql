--liquibase formatted sql

--changeset abondar:003-generate-ids
ALTER TABLE accounts ALTER COLUMN id SET DEFAULT gen_random_uuid();
ALTER TABLE contacts ALTER COLUMN id SET DEFAULT gen_random_uuid();

--rollback ALTER TABLE contacts ALTER COLUMN id DROP DEFAULT;
--rollback ALTER TABLE accounts ALTER COLUMN id DROP DEFAULT;
