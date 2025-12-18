-- Initialize PostgreSQL database
-- This script runs automatically when the PostgreSQL container starts

-- Create extensions (optional)
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- Example: Create a schema
CREATE SCHEMA IF NOT EXISTS app;

-- Example: Create tables
CREATE TABLE IF NOT EXISTS app.users (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    username VARCHAR(255) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Example: Create an index
CREATE INDEX IF NOT EXISTS idx_users_email ON app.users(email);
