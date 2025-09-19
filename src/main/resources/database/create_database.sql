-- Script para criar banco de dados PostgreSQL para sistema de frequência
-- Execute este script como superusuário (postgres)

-- Criar banco de dados
CREATE DATABASE frequencia_teste
    WITH 
    OWNER = postgres
    ENCODING = 'UTF8'
    LC_COLLATE = 'Portuguese_Brazil.1252'
    LC_CTYPE = 'Portuguese_Brazil.1252'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1;

-- Conectar ao banco criado
\c frequencia_teste;

-- Criar extensões úteis
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- As tabelas serão criadas automaticamente pelo Hibernate/JPA
-- Mas aqui estão os comandos SQL equivalentes para referência:

/*
CREATE TABLE funcionario (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    cargo VARCHAR(100),
    departamento VARCHAR(100),
    matricula VARCHAR(20) UNIQUE,
    email VARCHAR(100),
    data_admissao TIMESTAMP,
    data_cadastro TIMESTAMP DEFAULT NOW(),
    data_alteracao TIMESTAMP DEFAULT NOW(),
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE frequencia (
    id BIGSERIAL PRIMARY KEY,
    funcionario_id BIGINT NOT NULL REFERENCES funcionario(id),
    data DATE NOT NULL,
    status VARCHAR(50), -- 'P' (presente), 'F' (faltou), 'A' (atestado), 'L' (licença), 'FJ' (falta justificada)
    hora_entrada TIME,
    hora_saida TIME,
    hora_almoco_saida TIME,
    hora_almoco_retorno TIME,
    observacao TEXT,
    horas_trabalhadas DECIMAL(5,2),
    horas_extras DECIMAL(5,2),
    data_cadastro TIMESTAMP DEFAULT NOW(),
    data_alteracao TIMESTAMP DEFAULT NOW(),
    UNIQUE(funcionario_id, data)
);

-- Índices para melhorar performance
CREATE INDEX idx_funcionario_nome ON funcionario(nome);
CREATE INDEX idx_funcionario_matricula ON funcionario(matricula);
CREATE INDEX idx_funcionario_departamento ON funcionario(departamento);
CREATE INDEX idx_funcionario_ativo ON funcionario(ativo);

CREATE INDEX idx_frequencia_funcionario ON frequencia(funcionario_id);
CREATE INDEX idx_frequencia_data ON frequencia(data);
CREATE INDEX idx_frequencia_status ON frequencia(status);
CREATE INDEX idx_frequencia_funcionario_data ON frequencia(funcionario_id, data);
*/

-- Dados de exemplo para teste
INSERT INTO funcionario (nome, cargo, departamento, matricula, email, data_admissao) VALUES
('João Silva', 'Desenvolvedor', 'TI', 'MAT001', 'joao.silva@empresa.com', '2024-01-15 08:00:00'),
('Maria Santos', 'Analista', 'TI', 'MAT002', 'maria.santos@empresa.com', '2024-02-01 08:00:00'),
('Pedro Oliveira', 'Gerente', 'Vendas', 'MAT003', 'pedro.oliveira@empresa.com', '2024-01-10 08:00:00'),
('Ana Costa', 'Assistente', 'RH', 'MAT004', 'ana.costa@empresa.com', '2024-03-01 08:00:00'),
('Carlos Ferreira', 'Desenvolvedor', 'TI', 'MAT005', 'carlos.ferreira@empresa.com', '2024-02-15 08:00:00');

-- Exemplos de frequência para setembro de 2024
INSERT INTO frequencia (funcionario_id, data, status, hora_entrada, hora_saida, hora_almoco_saida, hora_almoco_retorno, horas_trabalhadas, horas_extras) VALUES
(1, '2024-09-01', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0),
(1, '2024-09-02', 'P', '08:00:00', '18:00:00', '12:00:00', '13:00:00', 9.0, 1.0),
(1, '2024-09-03', 'F', NULL, NULL, NULL, NULL, 0.0, 0.0),
(2, '2024-09-01', 'P', '08:30:00', '17:30:00', '12:00:00', '13:00:00', 8.0, 0.0),
(2, '2024-09-02', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0),
(2, '2024-09-03', 'A', NULL, NULL, NULL, NULL, 0.0, 0.0),
(3, '2024-09-01', 'P', '09:00:00', '18:00:00', '12:30:00', '13:30:00', 8.0, 0.0),
(3, '2024-09-02', 'P', '09:00:00', '19:00:00', '12:30:00', '13:30:00', 9.0, 1.0),
(3, '2024-09-03', 'P', '09:00:00', '18:00:00', '12:30:00', '13:30:00', 8.0, 0.0);

-- Comentários sobre o modelo normalizado
-- ✅ Vantagens deste modelo:
-- 1. Consultas simples: SELECT COUNT(*) FROM frequencia WHERE funcionario_id = 1 AND EXTRACT(MONTH FROM data) = 9 AND status = 'P'
-- 2. Não desperdiça colunas: cada dia vira uma linha
-- 3. Extensível: pode guardar múltiplas informações por dia
-- 4. Usa datas reais (DATE) em vez de colunas artificiais (dia_1, dia_2, ...)
-- 5. Facilita relatórios e análises temporais
-- 6. Permite histórico completo de alterações
