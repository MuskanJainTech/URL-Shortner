CREATE TABLE url_mapping (
    id SERIAL PRIMARY KEY,
    short_key VARCHAR(10) UNIQUE,
    long_url TEXT,
    created_at TIMESTAMP
);