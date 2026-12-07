ALTER TABLE usuarios ADD COLUMN permissao VARCHAR(20);

UPDATE usuarios SET permissao = 'ROLE_ADMIN' WHERE email = 'user1@email.com';
UPDATE usuarios SET permissao = 'ROLE_USER'  WHERE email = 'user2@email.com';

-- Senhas do seed (V2) passam a ser hashes BCrypt (user1 = 1234, user2 = 4321)
UPDATE usuarios SET senha = '$2y$10$aT5bY9pxMlrycHHkYXp93OlDN72QfzVwWb5JrG2Q4cHh9b5xlLDWC' WHERE email = 'user1@email.com';
UPDATE usuarios SET senha = '$2y$10$yobJr2/z3eVVI09gJl7DaezUYA63JdGZymVIY2M75.nPl7z8enorO' WHERE email = 'user2@email.com';
