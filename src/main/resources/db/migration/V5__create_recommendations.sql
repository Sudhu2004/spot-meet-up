CREATE TABLE recommendations (
    id                  BIGSERIAL PRIMARY KEY,
    room_id             BIGINT      NOT NULL REFERENCES rooms(id) ON DELETE CASCADE,
    day_of_week         VARCHAR(10) NOT NULL,
    meeting_time        TIME        NOT NULL,
    activity_type       VARCHAR(20) NOT NULL,
    area_name           VARCHAR(100),
    place_name          VARCHAR(200),
    place_latitude      DOUBLE PRECISION,
    place_longitude     DOUBLE PRECISION,
    attendance          INTEGER     NOT NULL DEFAULT 0,
    average_travel      DOUBLE PRECISION NOT NULL DEFAULT 0,
    score               DOUBLE PRECISION NOT NULL DEFAULT 0,
    confidence          DOUBLE PRECISION NOT NULL DEFAULT 0,
    reason              TEXT,
    created_at          TIMESTAMP   NOT NULL DEFAULT NOW()
);

CREATE TABLE recommendation_participants (
    id                  BIGSERIAL PRIMARY KEY,
    recommendation_id   BIGINT           NOT NULL REFERENCES recommendations(id) ON DELETE CASCADE,
    participant_id      BIGINT           NOT NULL REFERENCES participants(id) ON DELETE CASCADE,
    effective_score     DOUBLE PRECISION NOT NULL DEFAULT 0,
    can_attend          BOOLEAN          NOT NULL DEFAULT FALSE,
    travel_minutes      INTEGER          NOT NULL DEFAULT 0
);

CREATE INDEX idx_recommendations_room_id             ON recommendations (room_id);
CREATE INDEX idx_recommendation_participants_rec_id  ON recommendation_participants (recommendation_id);
CREATE INDEX idx_recommendation_participants_part_id ON recommendation_participants (participant_id);
