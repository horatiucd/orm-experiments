DROP TABLE IF EXISTS entity;
CREATE TABLE IF NOT EXISTS entity (
    id SERIAL PRIMARY KEY,
    dateLocalDate TIMESTAMP,
    dateLocalTime TIMESTAMP,
    dateLocalDateTime TIMESTAMP,
    dateZonedDateTime TIMESTAMPTZ,
    dateInstant TIMESTAMPTZ
);
