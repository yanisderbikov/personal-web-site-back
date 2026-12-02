CREATE TABLE lead (
    id            UUID PRIMARY KEY,
    name          VARCHAR(200)  NOT NULL,
    email         VARCHAR(320)  NOT NULL,
    market        VARCHAR(200)  NOT NULL,
    current_tool  VARCHAR(500),
    variant       VARCHAR(50)   NOT NULL,
    page_path     VARCHAR(500),
    referrer      VARCHAR(1000),
    utm_source    VARCHAR(200),
    utm_medium    VARCHAR(200),
    utm_campaign  VARCHAR(200),
    created_at    TIMESTAMPTZ   NOT NULL
);

CREATE INDEX lead_created_at_idx ON lead (created_at DESC);
CREATE INDEX lead_email_idx ON lead (email);
