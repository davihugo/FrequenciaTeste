# Script PowerShell para inserir dados de teste via API REST
$baseUrl = "http://localhost:8080/api"

Write-Host "Inserindo dados de teste para sistema mensal..." -ForegroundColor Green
Write-Host ""

# 1. Criar configuracao mensal para setembro/2024
Write-Host "Criando configuracao mensal..." -ForegroundColor Yellow
$configSetembro = @{
    ano = 2024
    mes = 9
    diasUteis = 21
    cargaHorariaPadrao = 8.0
    toleranciaAtrasoMinutos = 10
    dataLimiteLancamento = "2024-10-07"
    dataFechamentoFolha = "2024-10-10"
    statusMes = "ABERTO"
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/configuracao-mensal" -Method POST -Body $configSetembro -ContentType "application/json"
    Write-Host "Configuracao setembro/2024 criada" -ForegroundColor Green
} catch {
    Write-Host "Configuracao setembro/2024 ja existe ou erro: $($_.Exception.Message)" -ForegroundColor Yellow
}

# 2. Criar funcionario Ana Oliveira
Write-Host "Criando funcionarios..." -ForegroundColor Yellow
$anaOliveira = @{
    nome = "Ana Oliveira"
    cpf = "44455566677"
    email = "ana.oliveira@empresa.com"
    telefone = "(11) 98888-7777"
    departamento = "TI"
    cargo = "Desenvolvedora Senior"
    salario = 8500.00
    ativo = $true
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/funcionarios" -Method POST -Body $anaOliveira -ContentType "application/json"
    Write-Host "✅ Funcionária Ana Oliveira criada (ID: $($response.id))" -ForegroundColor Green
    $anaId = $response.id
} catch {
    Write-Host "⚠️ Ana Oliveira já existe ou erro: $($_.Exception.Message)" -ForegroundColor Yellow
    $anaId = 4  # Assumir ID 4
}

# 3. Criar funcionário Carlos Ferreira
$carlosFerreira = @{
    nome = "Carlos Ferreira"
    cpf = "55566677788"
    email = "carlos.ferreira@empresa.com"
    telefone = "(11) 97777-6666"
    departamento = "Vendas"
    cargo = "Vendedor"
    salario = 4500.00
    ativo = $true
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "$baseUrl/funcionarios" -Method POST -Body $carlosFerreira -ContentType "application/json"
    Write-Host "✅ Funcionário Carlos Ferreira criado (ID: $($response.id))" -ForegroundColor Green
    $carlosId = $response.id
} catch {
    Write-Host "⚠️ Carlos Ferreira já existe ou erro: $($_.Exception.Message)" -ForegroundColor Yellow
    $carlosId = 5  # Assumir ID 5
}

# 4. Inserir frequências para setembro/2024
Write-Host "📊 Inserindo frequências de setembro/2024..." -ForegroundColor Yellow

# Frequências para João Silva (ID 1) - Excelente desempenho
$frequenciasJoao = @(
    @{ funcionarioId = 1; data = "2024-09-02"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 1; data = "2024-09-03"; status = "P"; horaEntrada = "08:00"; horaSaida = "18:00"; horasTrabalhadas = 8.0; horasExtras = 1.0; observacao = "Hora extra" },
    @{ funcionarioId = 1; data = "2024-09-04"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 1; data = "2024-09-05"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 1; data = "2024-09-06"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 1; data = "2024-09-09"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 1; data = "2024-09-10"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 1; data = "2024-09-11"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 1; data = "2024-09-12"; status = "P"; horaEntrada = "08:00"; horaSaida = "19:00"; horasTrabalhadas = 8.0; horasExtras = 2.0; observacao = "Projeto urgente" },
    @{ funcionarioId = 1; data = "2024-09-13"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 1; data = "2024-09-16"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 1; data = "2024-09-17"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 1; data = "2024-09-18"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" }
)

# Frequências para Maria Santos (ID 2) - Desempenho médio
$frequenciasMaria = @(
    @{ funcionarioId = 2; data = "2024-09-02"; status = "P"; horaEntrada = "08:15"; horaSaida = "17:00"; horasTrabalhadas = 7.75; horasExtras = 0.0; observacao = "Atraso 15min" },
    @{ funcionarioId = 2; data = "2024-09-03"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 2; data = "2024-09-04"; status = "F"; horaEntrada = $null; horaSaida = $null; horasTrabalhadas = 0.0; horasExtras = 0.0; observacao = "Falta não justificada" },
    @{ funcionarioId = 2; data = "2024-09-05"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 2; data = "2024-09-06"; status = "P"; horaEntrada = "08:30"; horaSaida = "17:00"; horasTrabalhadas = 7.5; horasExtras = 0.0; observacao = "Atraso 30min" },
    @{ funcionarioId = 2; data = "2024-09-09"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 2; data = "2024-09-10"; status = "A"; horaEntrada = $null; horaSaida = $null; horasTrabalhadas = 0.0; horasExtras = 0.0; observacao = "Atestado médico" },
    @{ funcionarioId = 2; data = "2024-09-11"; status = "A"; horaEntrada = $null; horaSaida = $null; horasTrabalhadas = 0.0; horasExtras = 0.0; observacao = "Atestado médico" },
    @{ funcionarioId = 2; data = "2024-09-12"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Retorno atestado" },
    @{ funcionarioId = 2; data = "2024-09-13"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" }
)

# Frequências para Pedro Costa (ID 3) - Baixo desempenho
$frequenciasPedro = @(
    @{ funcionarioId = 3; data = "2024-09-02"; status = "F"; horaEntrada = $null; horaSaida = $null; horasTrabalhadas = 0.0; horasExtras = 0.0; observacao = "Falta não justificada" },
    @{ funcionarioId = 3; data = "2024-09-03"; status = "P"; horaEntrada = "09:00"; horaSaida = "17:00"; horasTrabalhadas = 7.0; horasExtras = 0.0; observacao = "Atraso 1h" },
    @{ funcionarioId = 3; data = "2024-09-04"; status = "F"; horaEntrada = $null; horaSaida = $null; horasTrabalhadas = 0.0; horasExtras = 0.0; observacao = "Falta não justificada" },
    @{ funcionarioId = 3; data = "2024-09-05"; status = "P"; horaEntrada = "08:45"; horaSaida = "16:30"; horasTrabalhadas = 6.75; horasExtras = 0.0; observacao = "Atraso e saída antecipada" },
    @{ funcionarioId = 3; data = "2024-09-06"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 3; data = "2024-09-09"; status = "F"; horaEntrada = $null; horaSaida = $null; horasTrabalhadas = 0.0; horasExtras = 0.0; observacao = "Falta não justificada" },
    @{ funcionarioId = 3; data = "2024-09-10"; status = "P"; horaEntrada = "08:30"; horaSaida = "17:00"; horasTrabalhadas = 7.5; horasExtras = 0.0; observacao = "Atraso 30min" },
    @{ funcionarioId = 3; data = "2024-09-11"; status = "F"; horaEntrada = $null; horaSaida = $null; horasTrabalhadas = 0.0; horasExtras = 0.0; observacao = "Falta não justificada" },
    @{ funcionarioId = 3; data = "2024-09-12"; status = "P"; horaEntrada = "08:00"; horaSaida = "17:00"; horasTrabalhadas = 8.0; horasExtras = 0.0; observacao = "Presente" },
    @{ funcionarioId = 3; data = "2024-09-13"; status = "F"; horaEntrada = $null; horaSaida = $null; horasTrabalhadas = 0.0; horasExtras = 0.0; observacao = "Falta não justificada" }
)

# Inserir todas as frequências
$todasFrequencias = $frequenciasJoao + $frequenciasMaria + $frequenciasPedro
$sucessos = 0
$erros = 0

foreach ($freq in $todasFrequencias) {
    try {
        $json = $freq | ConvertTo-Json
        $response = Invoke-RestMethod -Uri "$baseUrl/frequencias" -Method POST -Body $json -ContentType "application/json"
        $sucessos++
        Write-Host "." -NoNewline -ForegroundColor Green
    } catch {
        $erros++
        Write-Host "x" -NoNewline -ForegroundColor Red
    }
}

Write-Host ""
Write-Host "✅ Frequências inseridas: $sucessos sucessos, $erros erros" -ForegroundColor Green

# 5. Calcular resumo mensal para setembro/2024
Write-Host "🧮 Calculando resumo mensal para setembro/2024..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/resumo-mensal/calcular-todos/2024/9" -Method POST
    Write-Host "✅ Resumo mensal calculado para todos os funcionários" -ForegroundColor Green
} catch {
    Write-Host "⚠️ Erro ao calcular resumo mensal: $($_.Exception.Message)" -ForegroundColor Yellow
}

Write-Host ""
Write-Host "🎉 Dados de teste inseridos com sucesso!" -ForegroundColor Green
Write-Host ""
Write-Host "🔗 Agora você pode testar as APIs:" -ForegroundColor Cyan
Write-Host "• Dashboard: GET http://localhost:8080/api/resumo-mensal/dashboard/2024/9" -ForegroundColor White
Write-Host "• Ranking: GET http://localhost:8080/api/resumo-mensal/ranking/2024/9" -ForegroundColor White
Write-Host "• Baixa presença: GET http://localhost:8080/api/resumo-mensal/baixa-presenca/2024/9" -ForegroundColor White
Write-Host "• Configuração: GET http://localhost:8080/api/configuracao-mensal/2024/9" -ForegroundColor White
Write-Host ""
