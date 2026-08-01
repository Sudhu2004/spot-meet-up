CREATE TABLE votes (
    id                  BIGSERIAL PRIMARY KEY,
    recommendation_id   BIGINT   NOT NULL REFERENCES recommendations(id) ON DELETE CASCADE,
    participant_id      BIGINT   NOT NULL REFERENCES participants(id)    ON DELETE CASCADE,
    rank                INTEGER  NOT NULL DEFAULT 1,
    created_at          TIMESTAMP NOT NULL DEFAULT NOW(),
    UNIQUE (recommendation_id, participant_id)
);

CREATE INDEX idx_votes_recommendation_id ON votes (recommendation_id);
CREATE INDEX idx_votes_participant_id    ON votes (participant_id);
