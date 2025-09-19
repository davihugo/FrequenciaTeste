@echo off
echo Criando banco de dados PostgreSQL para o sistema de frequencia...
echo.

REM Definir variaveis
set PGPASSWORD=NovaSenhaSegura123
set PGUSER=postgres
set PGHOST=localhost
set PGPORT=5432

echo Conectando ao PostgreSQL e criando o banco...
psql -h %PGHOST% -p %PGPORT% -U %PGUSER% -d postgres -c "CREATE DATABASE frequencia_teste WITH OWNER = postgres ENCODING = 'UTF8' LC_COLLATE = 'C' LC_CTYPE = 'C';"

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✅ Banco de dados 'frequencia_teste' criado com sucesso!
    echo.
    echo Agora você pode executar a aplicação Spring Boot:
    echo mvnw.cmd spring-boot:run
) else (
    echo.
    echo ❌ Erro ao criar o banco de dados.
    echo Verifique se:
    echo - PostgreSQL está instalado e rodando
    echo - A senha está correta: NovaSenhaSegura123
    echo - O usuário postgres existe
)

echo.
pause
