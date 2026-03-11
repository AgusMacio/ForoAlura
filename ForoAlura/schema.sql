-- ============================================================
--  Foro Alura – Script de base de datos
--  PostgreSQL 14+
--  Ejecutar: psql -U postgres -f schema.sql
-- ============================================================

CREATE DATABASE foroalura
    WITH ENCODING 'UTF8'
    LC_COLLATE = 'es_ES.UTF-8'
    LC_CTYPE   = 'es_ES.UTF-8'
    TEMPLATE   = template0;

\c foroalura;

-- ── Tabla usuarios ───────────────────────────────────────────
CREATE TABLE IF NOT EXISTS usuarios (
    id        BIGSERIAL    PRIMARY KEY,
    nombre    VARCHAR(150) NOT NULL,
    email     VARCHAR(255) NOT NULL UNIQUE,
    password  VARCHAR(255) NOT NULL
);

-- ── Tabla tópicos ────────────────────────────────────────────
CREATE TYPE estado_topico AS ENUM ('ABIERTO', 'CERRADO', 'SOLUCIONADO');

CREATE TABLE IF NOT EXISTS topicos (
    id               BIGSERIAL       PRIMARY KEY,
    titulo           VARCHAR(500)    NOT NULL,
    mensaje          TEXT            NOT NULL,
    fecha_creacion   TIMESTAMP       NOT NULL DEFAULT NOW(),
    estado           estado_topico   NOT NULL DEFAULT 'ABIERTO',
    autor_id         BIGINT          NOT NULL REFERENCES usuarios(id),
    curso            VARCHAR(255)    NOT NULL,
    CONSTRAINT uq_titulo_mensaje UNIQUE (titulo, mensaje)
);

-- ── Tabla respuestas ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS respuestas (
    id               BIGSERIAL   PRIMARY KEY,
    mensaje          TEXT        NOT NULL,
    fecha_creacion   TIMESTAMP   NOT NULL DEFAULT NOW(),
    autor_id         BIGINT      NOT NULL REFERENCES usuarios(id),
    topico_id        BIGINT      NOT NULL REFERENCES topicos(id) ON DELETE CASCADE
);

-- ── Índices ──────────────────────────────────────────────────
CREATE INDEX IF NOT EXISTS idx_topicos_autor     ON topicos(autor_id);
CREATE INDEX IF NOT EXISTS idx_topicos_estado    ON topicos(estado);
CREATE INDEX IF NOT EXISTS idx_topicos_fecha     ON topicos(fecha_creacion DESC);
CREATE INDEX IF NOT EXISTS idx_respuestas_topico ON respuestas(topico_id);

-- ── Usuario de prueba (password: 123456) ─────────────────────
INSERT INTO usuarios (nombre, email, password) VALUES
    ('Admin', 'admin@foroalura.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.');
