CREATE TABLE professionals (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(80) NOT NULL UNIQUE,
    profile_image_url TEXT,
    break_start TIME NOT NULL,
    break_end TIME NOT NULL,
    CONSTRAINT chk_break_time
        CHECK (break_end > break_start)
);

CREATE TABLE services (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(80) NOT NULL UNIQUE,
    description TEXT,
    price NUMERIC(10,2) NOT NULL,
    service_image_url TEXT
);

CREATE TABLE scheduled_services (
    id BIGSERIAL PRIMARY KEY,
    professional_id BIGINT NOT NULL,
    service_id BIGINT NOT NULL,
    client_name VARCHAR(80) NOT NULL,
    scheduled_at TIMESTAMP NOT NULL,
    whatsapp VARCHAR(20),
    email VARCHAR(120),

    CONSTRAINT fk_scheduled_services_professional
        FOREIGN KEY (professional_id)
        REFERENCES professionals(id),

    CONSTRAINT fk_scheduled_services_service
        FOREIGN KEY (service_id)
        REFERENCES services(id)
);

CREATE INDEX idx_scheduled_services_date
ON scheduled_services (scheduled_at);
