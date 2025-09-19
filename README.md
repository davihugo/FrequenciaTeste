# Sistema de Controle de Frequência

Sistema completo para controle de frequência de funcionários utilizando o **modelo normalizado recomendado**, desenvolvido em Spring Boot com PostgreSQL.

## 🎯 Características do Modelo Normalizado

✅ **Vantagens deste modelo:**
- **Consultas simples**: `SELECT COUNT(*) FROM frequencia WHERE funcionario_id = 10 AND EXTRACT(MONTH FROM data) = 9 AND status = 'P'`
- **Não desperdiça colunas**: cada dia vira uma linha
- **Extensível**: pode guardar múltiplas informações por dia (entrada, saída, almoço, horas extras)
- **Usa datas reais**: utiliza tipo `DATE` em vez de colunas artificiais (dia_1, dia_2, ...)
- **Facilita relatórios**: análises temporais e estatísticas
- **Histórico completo**: rastreamento de alterações com timestamps

## 🏗️ Arquitetura

```
📁 Sistema de Frequência
├── 📋 Entidades JPA
│   ├── Funcionario (id, nome, cargo, departamento, matricula, email, etc.)
│   └── Frequencia (id, funcionario_id, data, status, horarios, horas_trabalhadas)
├── 🔍 Repositórios
│   ├── FuncionarioRepository (consultas customizadas)
│   └── FrequenciaRepository (relatórios e estatísticas)
├── ⚙️ Serviços
│   ├── FuncionarioService (CRUD e validações)
│   └── FrequenciaService (lógica de negócio e relatórios)
└── 🌐 Controllers REST
    ├── FuncionarioController (/api/funcionarios)
    └── FrequenciaController (/api/frequencias)
```

## 🗄️ Configuração do Banco PostgreSQL

### 1. Instalar PostgreSQL
- Baixe e instale o PostgreSQL: https://www.postgresql.org/download/
- Durante a instalação, defina a senha do usuário `postgres`

### 2. Criar o Banco de Dados
Execute o script SQL fornecido:

```bash
# Conectar ao PostgreSQL como superusuário
psql -U postgres -h localhost

# Executar o script de criação
\i src/main/resources/database/create_database.sql
```

Ou execute manualmente:
```sql
CREATE DATABASE frequencia_teste
    WITH 
    OWNER = postgres
    ENCODING = 'UTF8';
```

### 3. Configurar application.properties
O arquivo já está configurado com:
- URL: `jdbc:postgresql://localhost:5432/frequencia_teste`
- Usuário: `postgres`
- Senha: `postgres` (altere conforme necessário)

## 🚀 Como Executar

### 1. Pré-requisitos
- Java 17+
- PostgreSQL instalado e rodando
- Maven

### 2. Executar a aplicação
```bash
# Navegar para o diretório do projeto
cd frequenciaTeste

# Executar com Maven
./mvnw spring-boot:run

# Ou no Windows
mvnw.cmd spring-boot:run
```

### 3. Acessar a aplicação
- Backend API: http://localhost:8080
- Swagger (se configurado): http://localhost:8080/swagger-ui.html

## 📊 Status de Frequência

| Código | Descrição |
|--------|-----------|
| `P` | Presente |
| `F` | Faltou |
| `A` | Atestado |
| `L` | Licença |
| `FJ` | Falta Justificada |

## 🔗 Endpoints da API

### Funcionários (`/api/funcionarios`)
- `GET /` - Listar funcionários ativos
- `GET /todos` - Listar todos (incluindo inativos)
- `GET /{id}` - Buscar por ID
- `GET /matricula/{matricula}` - Buscar por matrícula
- `GET /buscar?nome=&departamento=&cargo=` - Busca com filtros
- `POST /` - Criar funcionário
- `PUT /{id}` - Atualizar funcionário
- `PATCH /{id}/desativar` - Desativar funcionário
- `PATCH /{id}/reativar` - Reativar funcionário
- `DELETE /{id}` - Deletar permanentemente

### Frequências (`/api/frequencias`)
- `POST /` - Registrar frequência completa
- `POST /marcar-presenca?funcionarioId=&data=` - Marcar presença rápida
- `POST /marcar-falta?funcionarioId=&data=&observacao=` - Marcar falta
- `GET /{id}` - Buscar por ID
- `GET /funcionario/{id}/data/{data}` - Buscar por funcionário e data
- `GET /funcionario/{id}/periodo?dataInicio=&dataFim=` - Buscar por período
- `GET /funcionario/{id}/mes/{mes}/ano/{ano}` - Buscar por mês/ano
- `GET /data/{data}` - Todos os funcionários em uma data
- `PUT /{id}` - Atualizar frequência
- `DELETE /{id}` - Deletar frequência

### Relatórios (`/api/frequencias/relatorio`)
- `GET /funcionario/{id}/mes/{mes}/ano/{ano}` - Relatório mensal
- `GET /departamento/{dept}?dataInicio=&dataFim=` - Relatório por departamento
- `GET /estatisticas/funcionario/{id}?dataInicio=&dataFim=` - Estatísticas

## 📈 Exemplos de Consultas SQL

```sql
-- Contar presenças de um funcionário no mês
SELECT COUNT(*) 
FROM frequencia 
WHERE funcionario_id = 1 
  AND EXTRACT(MONTH FROM data) = 9 
  AND EXTRACT(YEAR FROM data) = 2024 
  AND status = 'P';

-- Calcular horas trabalhadas no período
SELECT SUM(horas_trabalhadas) 
FROM frequencia 
WHERE funcionario_id = 1 
  AND data BETWEEN '2024-09-01' AND '2024-09-30' 
  AND status = 'P';

-- Relatório de frequência por departamento
SELECT f.nome, freq.data, freq.status, freq.horas_trabalhadas
FROM funcionario f
JOIN frequencia freq ON f.id = freq.funcionario_id
WHERE f.departamento = 'TI' 
  AND freq.data BETWEEN '2024-09-01' AND '2024-09-30'
ORDER BY f.nome, freq.data;
```

## 🧪 Dados de Teste

O sistema inclui dados de exemplo:
- 5 funcionários de diferentes departamentos
- Registros de frequência para setembro/2024
- Exemplos de presenças, faltas e atestados

## 🔧 Próximos Passos

1. ✅ Estrutura do banco (normalizada)
2. ✅ Backend Spring Boot completo
3. ✅ APIs REST funcionais
4. 🔄 Frontend web (em desenvolvimento)
5. 📊 Dashboard com gráficos
6. 📱 App mobile (futuro)

## 💡 Benefícios do Modelo Normalizado

Comparado ao modelo com colunas dia_1, dia_2, ..., dia_31:

**❌ Modelo antigo (desnormalizado):**
- Desperdício de espaço (31 colunas sempre, mesmo para fevereiro)
- Consultas complexas
- Difícil de estender
- Limitado a um mês

**✅ Modelo atual (normalizado):**
- Eficiente no uso de espaço
- Consultas SQL simples e intuitivas
- Facilmente extensível
- Suporte a qualquer período
- Melhor performance em relatórios
