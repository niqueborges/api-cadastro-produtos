CREATE TABLE IF NOT EXISTS produto (
    id UUID PRIMARY KEY,
    nome VARCHAR(80) NOT NULL,
    centavos INTEGER NOT NULL CHECK (centavos > 0)
);
