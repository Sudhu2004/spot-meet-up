-- Add custom activity options to rooms (for when organizer selects OTHER)
ALTER TABLE rooms
    ADD COLUMN IF NOT EXISTS custom_activity_options TEXT;

-- Participant leave support
ALTER TABLE participants
    ADD COLUMN IF NOT EXISTS is_left BOOLEAN NOT NULL DEFAULT FALSE,
    ADD COLUMN IF NOT EXISTS leave_message TEXT,
    ADD COLUMN IF NOT EXISTS left_at TIMESTAMP;
