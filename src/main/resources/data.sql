
-- Création des tables
CREATE TABLE IF NOT EXISTS console(
id INT PRIMARY KEY AUTO_INCREMENT NOT NULL,
name VARCHAR(50) UNIQUE NOT NULL,
manufacturer VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS game(
id INT PRIMARY KEY AUTO_INCREMENT NOT NULL,
title VARCHAR(50) NOT NULL,
type VARCHAR(50) NOT NULL,
publish_at DATE,
id_console INT NOT NULL
);

ALTER TABLE game
ADD CONSTRAINT fk_publish_console
FOREIGN KEY(id_console)
REFERENCES console(id)
ON DELETE CASCADE;

INSERT INTO console(name, manufacturer) VALUES
('PlayStation 5', 'Sony'),
('Nintendo Switch', 'Nintendo'),
('Xbox Series X', 'Microsoft'),
('Steam Deck', 'Valve');
