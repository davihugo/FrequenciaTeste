-- Script para inserir dados de teste do sistema de resumo mensal
-- Execute após criar as tabelas principais

-- 1. Inserir configurações mensais para 2024
INSERT INTO configuracao_mensal (ano, mes, dias_uteis, carga_horaria_padrao, tolerancia_atraso_minutos, 
                                data_limite_lancamento, data_fechamento_folha, status_mes, 
                                data_cadastro, data_alteracao) VALUES
(2024, 9, 21, 8.00, 10, '2024-10-07', '2024-10-10', 'ABERTO', NOW(), NOW()),
(2024, 8, 22, 8.00, 10, '2024-09-05', '2024-09-08', 'FECHADO', NOW(), NOW()),
(2024, 7, 23, 8.00, 10, '2024-08-05', '2024-08-08', 'FECHADO', NOW(), NOW()),
(2024, 10, 23, 8.00, 10, '2024-11-05', '2024-11-08', 'ABERTO', NOW(), NOW());

-- 2. Inserir feriados para setembro/2024
INSERT INTO feriados_mensais (configuracao_id, data_feriado) VALUES
((SELECT id FROM configuracao_mensal WHERE ano = 2024 AND mes = 9), '2024-09-07'); -- Independência

-- 3. Inserir mais frequências para setembro/2024 para testar o resumo mensal
-- Funcionário 1 - João Silva (bom desempenho)
INSERT INTO frequencia (funcionario_id, data, status, hora_entrada, hora_saida, 
                       horas_trabalhadas, horas_extras, observacao, data_cadastro, data_alteracao) VALUES
-- Semana 1 (02-06 setembro)
(1, '2024-09-02', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(1, '2024-09-03', 'P', '08:00', '18:00', 8.0, 1.0, 'Hora extra', NOW(), NOW()),
(1, '2024-09-04', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(1, '2024-09-05', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(1, '2024-09-06', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),

-- Semana 2 (09-13 setembro) - 07 foi feriado
(1, '2024-09-09', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(1, '2024-09-10', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(1, '2024-09-11', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(1, '2024-09-12', 'P', '08:00', '19:00', 8.0, 2.0, 'Hora extra projeto', NOW(), NOW()),
(1, '2024-09-13', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),

-- Semana 3 (16-20 setembro)
(1, '2024-09-16', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(1, '2024-09-17', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(1, '2024-09-18', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW());

-- Funcionário 2 - Maria Santos (desempenho médio)
INSERT INTO frequencia (funcionario_id, data, status, hora_entrada, hora_saida, 
                       horas_trabalhadas, horas_extras, observacao, data_cadastro, data_alteracao) VALUES
-- Semana 1
(2, '2024-09-02', 'P', '08:15', '17:00', 7.75, 0.0, 'Atraso 15min', NOW(), NOW()),
(2, '2024-09-03', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(2, '2024-09-04', 'F', NULL, NULL, 0.0, 0.0, 'Falta não justificada', NOW(), NOW()),
(2, '2024-09-05', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(2, '2024-09-06', 'P', '08:30', '17:00', 7.5, 0.0, 'Atraso 30min', NOW(), NOW()),

-- Semana 2
(2, '2024-09-09', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(2, '2024-09-10', 'A', NULL, NULL, 0.0, 0.0, 'Atestado médico', NOW(), NOW()),
(2, '2024-09-11', 'A', NULL, NULL, 0.0, 0.0, 'Atestado médico', NOW(), NOW()),
(2, '2024-09-12', 'P', '08:00', '17:00', 8.0, 0.0, 'Retorno atestado', NOW(), NOW()),
(2, '2024-09-13', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),

-- Semana 3
(2, '2024-09-16', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(2, '2024-09-17', 'F', NULL, NULL, 0.0, 0.0, 'Falta não justificada', NOW(), NOW()),
(2, '2024-09-18', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW());

-- Funcionário 3 - Pedro Costa (baixo desempenho)
INSERT INTO frequencia (funcionario_id, data, status, hora_entrada, hora_saida, 
                       horas_trabalhadas, horas_extras, observacao, data_cadastro, data_alteracao) VALUES
-- Semana 1
(3, '2024-09-02', 'F', NULL, NULL, 0.0, 0.0, 'Falta não justificada', NOW(), NOW()),
(3, '2024-09-03', 'P', '09:00', '17:00', 7.0, 0.0, 'Atraso 1h', NOW(), NOW()),
(3, '2024-09-04', 'F', NULL, NULL, 0.0, 0.0, 'Falta não justificada', NOW(), NOW()),
(3, '2024-09-05', 'P', '08:45', '16:30', 6.75, 0.0, 'Atraso e saída antecipada', NOW(), NOW()),
(3, '2024-09-06', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),

-- Semana 2
(3, '2024-09-09', 'F', NULL, NULL, 0.0, 0.0, 'Falta não justificada', NOW(), NOW()),
(3, '2024-09-10', 'P', '08:30', '17:00', 7.5, 0.0, 'Atraso 30min', NOW(), NOW()),
(3, '2024-09-11', 'F', NULL, NULL, 0.0, 0.0, 'Falta não justificada', NOW(), NOW()),
(3, '2024-09-12', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(3, '2024-09-13', 'F', NULL, NULL, 0.0, 0.0, 'Falta não justificada', NOW(), NOW()),

-- Semana 3
(3, '2024-09-16', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(3, '2024-09-17', 'F', NULL, NULL, 0.0, 0.0, 'Falta não justificada', NOW(), NOW()),
(3, '2024-09-18', 'P', '09:30', '17:00', 6.5, 0.0, 'Atraso 1h30', NOW(), NOW());

-- Adicionar mais funcionários se existirem
-- Funcionário 4 - Ana Oliveira (excelente desempenho)
INSERT INTO funcionario (nome, cpf, email, telefone, departamento, cargo, salario, ativo, data_cadastro, data_alteracao) 
VALUES ('Ana Oliveira', '44455566677', 'ana.oliveira@empresa.com', '(11) 98888-7777', 'TI', 'Desenvolvedora Senior', 8500.00, true, NOW(), NOW());

INSERT INTO frequencia (funcionario_id, data, status, hora_entrada, hora_saida, 
                       horas_trabalhadas, horas_extras, observacao, data_cadastro, data_alteracao) VALUES
-- Ana Oliveira - Setembro 2024 (excelente desempenho)
(4, '2024-09-02', 'P', '07:45', '18:00', 8.0, 1.25, 'Chegada antecipada + extra', NOW(), NOW()),
(4, '2024-09-03', 'P', '08:00', '19:00', 8.0, 2.0, 'Projeto urgente', NOW(), NOW()),
(4, '2024-09-04', 'P', '07:50', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(4, '2024-09-05', 'P', '08:00', '18:30', 8.0, 1.5, 'Entrega de projeto', NOW(), NOW()),
(4, '2024-09-06', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),

(4, '2024-09-09', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(4, '2024-09-10', 'P', '08:00', '20:00', 8.0, 3.0, 'Deploy sistema', NOW(), NOW()),
(4, '2024-09-11', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(4, '2024-09-12', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(4, '2024-09-13', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),

(4, '2024-09-16', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(4, '2024-09-17', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(4, '2024-09-18', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW());

-- Funcionário 5 - Carlos Ferreira (departamento Vendas)
INSERT INTO funcionario (nome, cpf, email, telefone, departamento, cargo, salario, ativo, data_cadastro, data_alteracao) 
VALUES ('Carlos Ferreira', '55566677788', 'carlos.ferreira@empresa.com', '(11) 97777-6666', 'Vendas', 'Vendedor', 4500.00, true, NOW(), NOW());

INSERT INTO frequencia (funcionario_id, data, status, hora_entrada, hora_saida, 
                       horas_trabalhadas, horas_extras, observacao, data_cadastro, data_alteracao) VALUES
-- Carlos Ferreira - Setembro 2024 (desempenho bom)
(5, '2024-09-02', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(5, '2024-09-03', 'P', '08:00', '18:00', 8.0, 1.0, 'Reunião com cliente', NOW(), NOW()),
(5, '2024-09-04', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(5, '2024-09-05', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(5, '2024-09-06', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),

(5, '2024-09-09', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(5, '2024-09-10', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(5, '2024-09-11', 'F', NULL, NULL, 0.0, 0.0, 'Visita cliente fora da cidade', NOW(), NOW()),
(5, '2024-09-12', 'P', '08:00', '19:00', 8.0, 2.0, 'Fechamento de vendas', NOW(), NOW()),
(5, '2024-09-13', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),

(5, '2024-09-16', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(5, '2024-09-17', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(5, '2024-09-18', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW());

-- Dados para agosto/2024 (mês fechado) para comparação
INSERT INTO frequencia (funcionario_id, data, status, hora_entrada, hora_saida, 
                       horas_trabalhadas, horas_extras, observacao, data_cadastro, data_alteracao) VALUES
-- João Silva - Agosto 2024 (alguns dias de exemplo)
(1, '2024-08-01', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(1, '2024-08-02', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(1, '2024-08-05', 'P', '08:00', '18:00', 8.0, 1.0, 'Hora extra', NOW(), NOW()),
(1, '2024-08-06', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(1, '2024-08-07', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(1, '2024-08-08', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(1, '2024-08-09', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),

-- Maria Santos - Agosto 2024
(2, '2024-08-01', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(2, '2024-08-02', 'F', NULL, NULL, 0.0, 0.0, 'Falta', NOW(), NOW()),
(2, '2024-08-05', 'P', '08:15', '17:00', 7.75, 0.0, 'Atraso', NOW(), NOW()),
(2, '2024-08-06', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(2, '2024-08-07', 'A', NULL, NULL, 0.0, 0.0, 'Atestado', NOW(), NOW()),
(2, '2024-08-08', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW()),
(2, '2024-08-09', 'P', '08:00', '17:00', 8.0, 0.0, 'Presente', NOW(), NOW());

-- Inserir alguns resumos mensais já calculados para agosto (mês fechado)
INSERT INTO frequencia_resumo_mensal (funcionario_id, ano, mes, total_dias_uteis, total_presencas, 
                                     total_faltas, total_atestados, total_horas_trabalhadas, 
                                     total_horas_extras, percentual_presenca, status_fechamento,
                                     data_cadastro, data_alteracao) VALUES
(1, 2024, 8, 22, 20, 1, 1, 160.0, 5.0, 90.91, 'FECHADO', NOW(), NOW()),
(2, 2024, 8, 22, 18, 2, 2, 144.0, 0.0, 81.82, 'FECHADO', NOW(), NOW()),
(3, 2024, 8, 22, 12, 8, 2, 96.0, 0.0, 54.55, 'FECHADO', NOW(), NOW());

COMMIT;
