CREATE TABLE rooms (
    id               BIGSERIAL PRIMARY KEY,
    room_code        VARCHAR(12)  NOT NULL UNIQUE,
    name             VARCHAR(200) NOT NULL,
    description      TEXT,
    status           VARCHAR(20)  NOT NULL DEFAULT 'COLLECTING',
    expiry_time      TIMESTAMP    NOT NULL,
    organizer_token  VARCHAR(64)  NOT NULL UNIQUE,
    possible_days    VARCHAR(100) NOT NULL,
    activity_types   VARCHAR(200) NOT NULL,
    created_at       TIMESTAMP    NOT NULL DEFAULT NOW(),
    updated_at       TIMESTAMP    NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_rooms_room_code       ON rooms (room_code);
CREATE INDEX idx_rooms_organizer_token ON rooms (organizer_token);
CREATE INDEX idx_rooms_status          ON rooms (status);
