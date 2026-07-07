CREATE TABLE habits
(
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(120) NOT NULL,
    description TEXT,
    created_at  TIMESTAMP    NOT NULL DEFAULT now()
);

CREATE TABLE habit_completions
(
    id              BIGSERIAL PRIMARY KEY,
    habit_id        BIGINT NOT NULL REFERENCES habits (id) ON DELETE CASCADE,
    completion_date DATE   NOT NULL,
    UNIQUE (habit_id, completion_date)
);