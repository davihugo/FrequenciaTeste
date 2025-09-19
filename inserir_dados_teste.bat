@echo off
echo Inserindo dados fictícios no sistema de frequência...
echo.

REM Definir variáveis
set PGPASSWORD=NovaSenhaSegura123
set PGUSER=postgres
set PGHOST=localhost
set PGPORT=5432
set PGDATABASE=frequencia_teste

echo Conectando ao banco frequencia_teste e inserindo dados...
psql -h %PGHOST% -p %PGPORT% -U %PGUSER% -d %PGDATABASE% -f "src/main/resources/database/dados_teste.sql"

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✅ Dados fictícios inseridos com sucesso!
    echo.
    echo 📊 Dados inseridos:
    echo - 15 funcionários de 4 departamentos diferentes
    echo - Registros de frequência para setembro/2024
    echo - Diferentes tipos de status: P, F, A, L, FJ
    echo - Horários variados e horas extras
    echo.
    echo Agora você pode testar as APIs:
    echo - GET http://localhost:8080/api/funcionarios
    echo - GET http://localhost:8080/api/frequencias/data/2024-09-02
    echo - GET http://localhost:8080/api/frequencias/relatorio/funcionario/1/mes/9/ano/2024
) else (
    echo.
    echo ❌ Erro ao inserir dados de teste.
    echo Verifique se:
    echo - O banco frequencia_teste existe
    echo - A aplicação Spring Boot foi executada pelo menos uma vez
    echo - As tabelas foram criadas pelo Hibernate
)

echo.
pause
