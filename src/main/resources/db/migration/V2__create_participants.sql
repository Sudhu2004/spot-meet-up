CREATE TABLE participants (
    id                          BIGSERIAL PRIMARY KEY,
    room_id                     BIGINT       NOT NULL REFERENCES rooms(id) ON DELETE CASCADE,
    name                        VARCHAR(100) NOT NULL,
    start_location              VARCHAR(300),
    latitude                    DOUBLE PRECISION,
    longitude                   DOUBLE PRECISION,
    travel_mode                 VARCHAR(20),
    comfortable_travel_minutes  INTEGER,
    edit_token                  VARCHAR(64)  NOT NULL UNIQUE,
    step_completed              INTEGER      NOT NULL DEFAULT 0,
    created_at                  TIMESTAMP    NOT NULL DEFAULT NOW(),
    updated_at                  TIMESTAMP    NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_participants_room_id    ON participants (room_id);
CREATE INDEX idx_participants_edit_token ON participants (edit_token);
