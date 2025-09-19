-- Script para inserir dados fictícios no sistema de frequência
-- Execute após criar o banco e executar a aplicação pela primeira vez

-- Limpar dados existentes (opcional)
DELETE FROM frequencia;
DELETE FROM funcionario;

-- Resetar sequências
ALTER SEQUENCE funcionario_id_seq RESTART WITH 1;
ALTER SEQUENCE frequencia_id_seq RESTART WITH 1;

-- Inserir funcionários de teste
INSERT INTO funcionario (nome, cargo, departamento, matricula, email, data_admissao, data_cadastro, data_alteracao, ativo) VALUES
-- Departamento TI
('João Silva Santos', 'Desenvolvedor Senior', 'TI', 'MAT001', 'joao.silva@empresa.com', '2024-01-15 08:00:00', NOW(), NOW(), true),
('Maria Oliveira Costa', 'Analista de Sistemas', 'TI', 'MAT002', 'maria.oliveira@empresa.com', '2024-02-01 08:00:00', NOW(), NOW(), true),
('Carlos Ferreira Lima', 'Desenvolvedor Pleno', 'TI', 'MAT003', 'carlos.ferreira@empresa.com', '2024-02-15 08:00:00', NOW(), NOW(), true),
('Ana Paula Rodrigues', 'Tech Lead', 'TI', 'MAT004', 'ana.rodrigues@empresa.com', '2023-11-10 08:00:00', NOW(), NOW(), true),
('Pedro Henrique Alves', 'DevOps Engineer', 'TI', 'MAT005', 'pedro.alves@empresa.com', '2024-03-01 08:00:00', NOW(), NOW(), true),

-- Departamento RH
('Juliana Martins', 'Gerente de RH', 'RH', 'MAT006', 'juliana.martins@empresa.com', '2023-08-15 08:00:00', NOW(), NOW(), true),
('Roberto Carlos Souza', 'Analista de RH', 'RH', 'MAT007', 'roberto.souza@empresa.com', '2024-01-20 08:00:00', NOW(), NOW(), true),
('Fernanda Silva', 'Assistente de RH', 'RH', 'MAT008', 'fernanda.silva@empresa.com', '2024-04-01 08:00:00', NOW(), NOW(), true),

-- Departamento Vendas
('Ricardo Pereira', 'Gerente de Vendas', 'Vendas', 'MAT009', 'ricardo.pereira@empresa.com', '2023-09-01 08:00:00', NOW(), NOW(), true),
('Camila Santos', 'Vendedora Senior', 'Vendas', 'MAT010', 'camila.santos@empresa.com', '2024-01-10 08:00:00', NOW(), NOW(), true),
('Bruno Oliveira', 'Vendedor Pleno', 'Vendas', 'MAT011', 'bruno.oliveira@empresa.com', '2024-03-15 08:00:00', NOW(), NOW(), true),
('Larissa Costa', 'Vendedora Junior', 'Vendas', 'MAT012', 'larissa.costa@empresa.com', '2024-05-01 08:00:00', NOW(), NOW(), true),

-- Departamento Financeiro
('Marcos Antonio', 'Controller', 'Financeiro', 'MAT013', 'marcos.antonio@empresa.com', '2023-07-01 08:00:00', NOW(), NOW(), true),
('Patrícia Lima', 'Analista Financeiro', 'Financeiro', 'MAT014', 'patricia.lima@empresa.com', '2024-02-10 08:00:00', NOW(), NOW(), true),
('Gabriel Rocha', 'Assistente Financeiro', 'Financeiro', 'MAT015', 'gabriel.rocha@empresa.com', '2024-06-01 08:00:00', NOW(), NOW(), true);

-- Inserir registros de frequência para setembro de 2024
-- Funcionário 1 - João Silva (Desenvolvedor) - Muito pontual
INSERT INTO frequencia (funcionario_id, data, status, hora_entrada, hora_saida, hora_almoco_saida, hora_almoco_retorno, horas_trabalhadas, horas_extras, data_cadastro, data_alteracao) VALUES
(1, '2024-09-02', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(1, '2024-09-03', 'P', '08:00:00', '18:00:00', '12:00:00', '13:00:00', 9.0, 1.0, NOW(), NOW()),
(1, '2024-09-04', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(1, '2024-09-05', 'P', '08:00:00', '17:30:00', '12:00:00', '13:00:00', 8.5, 0.5, NOW(), NOW()),
(1, '2024-09-06', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(1, '2024-09-09', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(1, '2024-09-10', 'P', '08:00:00', '19:00:00', '12:00:00', '13:00:00', 10.0, 2.0, NOW(), NOW()),
(1, '2024-09-11', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(1, '2024-09-12', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(1, '2024-09-13', 'F', NULL, NULL, NULL, NULL, 0.0, 0.0, NOW(), NOW()),

-- Funcionário 2 - Maria Oliveira (Analista) - Algumas faltas
INSERT INTO frequencia (funcionario_id, data, status, hora_entrada, hora_saida, hora_almoco_saida, hora_almoco_retorno, horas_trabalhadas, horas_extras, observacao, data_cadastro, data_alteracao) VALUES
(2, '2024-09-02', 'P', '08:30:00', '17:30:00', '12:00:00', '13:00:00', 8.0, 0.0, NULL, NOW(), NOW()),
(2, '2024-09-03', 'P', '08:15:00', '17:15:00', '12:00:00', '13:00:00', 8.0, 0.0, NULL, NOW(), NOW()),
(2, '2024-09-04', 'A', NULL, NULL, NULL, NULL, 0.0, 0.0, 'Atestado médico', NOW(), NOW()),
(2, '2024-09-05', 'P', '08:30:00', '17:30:00', '12:00:00', '13:00:00', 8.0, 0.0, NULL, NOW(), NOW()),
(2, '2024-09-06', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NULL, NOW(), NOW()),
(2, '2024-09-09', 'P', '08:30:00', '17:30:00', '12:00:00', '13:00:00', 8.0, 0.0, NULL, NOW(), NOW()),
(2, '2024-09-10', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NULL, NOW(), NOW()),
(2, '2024-09-11', 'F', NULL, NULL, NULL, NULL, 0.0, 0.0, 'Falta não justificada', NOW(), NOW()),
(2, '2024-09-12', 'P', '08:30:00', '17:30:00', '12:00:00', '13:00:00', 8.0, 0.0, NULL, NOW(), NOW()),
(2, '2024-09-13', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NULL, NOW(), NOW()),

-- Funcionário 3 - Carlos Ferreira (Desenvolvedor) - Horário flexível
INSERT INTO frequencia (funcionario_id, data, status, hora_entrada, hora_saida, hora_almoco_saida, hora_almoco_retorno, horas_trabalhadas, horas_extras, data_cadastro, data_alteracao) VALUES
(3, '2024-09-02', 'P', '09:00:00', '18:00:00', '12:30:00', '13:30:00', 8.0, 0.0, NOW(), NOW()),
(3, '2024-09-03', 'P', '09:00:00', '19:30:00', '12:30:00', '13:30:00', 9.5, 1.5, NOW(), NOW()),
(3, '2024-09-04', 'P', '09:00:00', '18:00:00', '12:30:00', '13:30:00', 8.0, 0.0, NOW(), NOW()),
(3, '2024-09-05', 'P', '09:00:00', '18:00:00', '12:30:00', '13:30:00', 8.0, 0.0, NOW(), NOW()),
(3, '2024-09-06', 'P', '09:00:00', '18:00:00', '12:30:00', '13:30:00', 8.0, 0.0, NOW(), NOW()),
(3, '2024-09-09', 'P', '09:00:00', '18:00:00', '12:30:00', '13:30:00', 8.0, 0.0, NOW(), NOW()),
(3, '2024-09-10', 'P', '09:00:00', '20:00:00', '12:30:00', '13:30:00', 10.0, 2.0, NOW(), NOW()),
(3, '2024-09-11', 'P', '09:00:00', '18:00:00', '12:30:00', '13:30:00', 8.0, 0.0, NOW(), NOW()),
(3, '2024-09-12', 'P', '09:00:00', '18:00:00', '12:30:00', '13:30:00', 8.0, 0.0, NOW(), NOW()),
(3, '2024-09-13', 'P', '09:00:00', '18:00:00', '12:30:00', '13:30:00', 8.0, 0.0, NOW(), NOW()),

-- Funcionário 6 - Juliana Martins (Gerente RH) - Horário executivo
INSERT INTO frequencia (funcionario_id, data, status, hora_entrada, hora_saida, hora_almoco_saida, hora_almoco_retorno, horas_trabalhadas, horas_extras, data_cadastro, data_alteracao) VALUES
(6, '2024-09-02', 'P', '07:30:00', '17:30:00', '12:00:00', '13:00:00', 9.0, 1.0, NOW(), NOW()),
(6, '2024-09-03', 'P', '07:30:00', '18:00:00', '12:00:00', '13:00:00', 9.5, 1.5, NOW(), NOW()),
(6, '2024-09-04', 'P', '07:30:00', '17:30:00', '12:00:00', '13:00:00', 9.0, 1.0, NOW(), NOW()),
(6, '2024-09-05', 'P', '07:30:00', '17:30:00', '12:00:00', '13:00:00', 9.0, 1.0, NOW(), NOW()),
(6, '2024-09-06', 'P', '07:30:00', '17:30:00', '12:00:00', '13:00:00', 9.0, 1.0, NOW(), NOW()),
(6, '2024-09-09', 'P', '07:30:00', '17:30:00', '12:00:00', '13:00:00', 9.0, 1.0, NOW(), NOW()),
(6, '2024-09-10', 'P', '07:30:00', '19:00:00', '12:00:00', '13:00:00', 10.5, 2.5, NOW(), NOW()),
(6, '2024-09-11', 'P', '07:30:00', '17:30:00', '12:00:00', '13:00:00', 9.0, 1.0, NOW(), NOW()),
(6, '2024-09-12', 'P', '07:30:00', '17:30:00', '12:00:00', '13:00:00', 9.0, 1.0, NOW(), NOW()),
(6, '2024-09-13', 'P', '07:30:00', '17:30:00', '12:00:00', '13:00:00', 9.0, 1.0, NOW(), NOW()),

-- Funcionário 9 - Ricardo Pereira (Gerente Vendas) - Viagens frequentes
INSERT INTO frequencia (funcionario_id, data, status, hora_entrada, hora_saida, hora_almoco_saida, hora_almoco_retorno, horas_trabalhadas, horas_extras, observacao, data_cadastro, data_alteracao) VALUES
(9, '2024-09-02', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NULL, NOW(), NOW()),
(9, '2024-09-03', 'L', NULL, NULL, NULL, NULL, 0.0, 0.0, 'Viagem a trabalho - São Paulo', NOW(), NOW()),
(9, '2024-09-04', 'L', NULL, NULL, NULL, NULL, 0.0, 0.0, 'Viagem a trabalho - São Paulo', NOW(), NOW()),
(9, '2024-09-05', 'P', '08:00:00', '19:00:00', '12:00:00', '13:00:00', 10.0, 2.0, 'Retorno de viagem', NOW(), NOW()),
(9, '2024-09-06', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NULL, NOW(), NOW()),
(9, '2024-09-09', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NULL, NOW(), NOW()),
(9, '2024-09-10', 'P', '08:00:00', '18:00:00', '12:00:00', '13:00:00', 9.0, 1.0, NULL, NOW(), NOW()),
(9, '2024-09-11', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NULL, NOW(), NOW()),
(9, '2024-09-12', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NULL, NOW(), NOW()),
(9, '2024-09-13', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NULL, NOW(), NOW()),

-- Funcionário 10 - Camila Santos (Vendedora) - Horário comercial
INSERT INTO frequencia (funcionario_id, data, status, hora_entrada, hora_saida, hora_almoco_saida, hora_almoco_retorno, horas_trabalhadas, horas_extras, data_cadastro, data_alteracao) VALUES
(10, '2024-09-02', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(10, '2024-09-03', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(10, '2024-09-04', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(10, '2024-09-05', 'P', '08:00:00', '18:00:00', '12:00:00', '13:00:00', 9.0, 1.0, NOW(), NOW()),
(10, '2024-09-06', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(10, '2024-09-09', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(10, '2024-09-10', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(10, '2024-09-11', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(10, '2024-09-12', 'FJ', NULL, NULL, NULL, NULL, 0.0, 0.0, NOW(), NOW()),
(10, '2024-09-13', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),

-- Adicionar mais registros para outros funcionários (amostra menor)
INSERT INTO frequencia (funcionario_id, data, status, hora_entrada, hora_saida, hora_almoco_saida, hora_almoco_retorno, horas_trabalhadas, horas_extras, data_cadastro, data_alteracao) VALUES
-- Funcionário 13 - Marcos Antonio (Controller)
(13, '2024-09-02', 'P', '07:00:00', '16:00:00', '11:30:00', '12:30:00', 8.0, 0.0, NOW(), NOW()),
(13, '2024-09-03', 'P', '07:00:00', '17:00:00', '11:30:00', '12:30:00', 9.0, 1.0, NOW(), NOW()),
(13, '2024-09-04', 'P', '07:00:00', '16:00:00', '11:30:00', '12:30:00', 8.0, 0.0, NOW(), NOW()),
(13, '2024-09-05', 'P', '07:00:00', '16:00:00', '11:30:00', '12:30:00', 8.0, 0.0, NOW(), NOW()),
(13, '2024-09-06', 'P', '07:00:00', '16:00:00', '11:30:00', '12:30:00', 8.0, 0.0, NOW(), NOW()),

-- Funcionário 15 - Gabriel Rocha (Assistente Financeiro) - Funcionário novo
(15, '2024-09-09', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(15, '2024-09-10', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(15, '2024-09-11', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(15, '2024-09-12', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW()),
(15, '2024-09-13', 'P', '08:00:00', '17:00:00', '12:00:00', '13:00:00', 8.0, 0.0, NOW(), NOW());

-- Verificar dados inseridos
SELECT 'Funcionários cadastrados:' as info, COUNT(*) as total FROM funcionario;
SELECT 'Registros de frequência:' as info, COUNT(*) as total FROM frequencia;
SELECT 'Frequência por departamento:' as info, f.departamento, COUNT(freq.id) as registros 
FROM funcionario f 
LEFT JOIN frequencia freq ON f.id = freq.funcionario_id 
GROUP BY f.departamento 
ORDER BY f.departamento;
