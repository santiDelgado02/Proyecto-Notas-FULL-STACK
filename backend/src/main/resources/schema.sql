-- =====================================================
-- Schema simplificado para Notes App
-- Base: PostgreSQL
-- =====================================================

-- ===================== TABLA NOTES =====================
CREATE TABLE IF NOT EXISTS notes (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    content TEXT,
    archived BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===================== TABLA CATEGORIES =====================
CREATE TABLE IF NOT EXISTS categories (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

-- ===================== TABLA INTERMEDIA NOTE_CATEGORIES =====================
CREATE TABLE IF NOT EXISTS note_categories (
    note_id INT NOT NULL,
    category_id INT NOT NULL,
    PRIMARY KEY (note_id, category_id),
    CONSTRAINT fk_note FOREIGN KEY (note_id)
        REFERENCES notes(id) ON DELETE CASCADE,
    CONSTRAINT fk_category FOREIGN KEY (category_id)
        REFERENCES categories(id) ON DELETE CASCADE
);

-- ===================== INDICES =====================
CREATE INDEX IF NOT EXISTS idx_note_categories_note_id ON note_categories(note_id);
CREATE INDEX IF NOT EXISTS idx_note_categories_category_id ON note_categories(category_id);
