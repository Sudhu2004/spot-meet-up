CREATE TABLE preferences (
    id                  BIGSERIAL PRIMARY KEY,
    participant_id      BIGINT       NOT NULL REFERENCES participants(id) ON DELETE CASCADE,
    priority            INTEGER      NOT NULL,
    activity_type       VARCHAR(20)  NOT NULL,
    location_type       VARCHAR(10)  NOT NULL,
    area_name           VARCHAR(100),
    place_name          VARCHAR(200),
    place_provider_id   VARCHAR(200),
    place_latitude      DOUBLE PRECISION,
    place_longitude     DOUBLE PRECISION,
    travel_override     BOOLEAN      NOT NULL DEFAULT FALSE,
    estimated_travel_minutes INTEGER
);

CREATE INDEX idx_preferences_participant_id ON preferences (participant_id);
