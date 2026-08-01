CREATE TABLE availability_slots (
    id               BIGSERIAL PRIMARY KEY,
    participant_id   BIGINT   NOT NULL REFERENCES participants(id) ON DELETE CASCADE,
    day_of_week      VARCHAR(10) NOT NULL,
    available_from   TIME     NOT NULL,
    available_until  TIME     NOT NULL
);

CREATE INDEX idx_availability_slots_participant_id ON availability_slots (participant_id);
