CREATE DATABASE IF NOT EXISTS cadastro_veiculos
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE cadastro_veiculos;

SHOW DATABASES LIKE 'cadastro_veiculos';
SELECT DATABASE();
SHOW CREATE DATABASE cadastro_veiculos;
SHOW TABLES;

-- Execute após iniciar a API e cadastrar pelo menos um veículo:
-- SELECT * FROM veiculos;
