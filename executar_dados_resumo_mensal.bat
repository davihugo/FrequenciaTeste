@echo off
echo Executando insercoes de dados para teste do sistema de resumo mensal...
echo.

psql -U postgres -d frequencia_teste -f "src/main/resources/database/dados_resumo_mensal.sql"

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✓ Dados de teste inseridos com sucesso!
    echo.
    echo Dados inseridos:
    echo - 4 configuracoes mensais (jul-out 2024)
    echo - 1 feriado (07/09 - Independencia)
    echo - 5 funcionarios com frequencias variadas
    echo - Dados de setembro/2024 (mes aberto)
    echo - Dados de agosto/2024 (mes fechado)
    echo - Resumos mensais pre-calculados para agosto
    echo.
    echo Agora voce pode testar:
    echo - GET /api/resumo-mensal/calcular-todos/2024/9
    echo - GET /api/resumo-mensal/ranking/2024/9
    echo - GET /api/resumo-mensal/dashboard/2024/9
    echo - GET /api/configuracao-mensal/2024/9
) else (
    echo.
    echo ✗ Erro ao inserir dados!
    echo Verifique se o PostgreSQL esta rodando e o banco existe.
)

pause
