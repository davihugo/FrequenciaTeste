# 🧪 Testes da API - Frequência de Servidores

## 📋 Como Testar a Nova Funcionalidade

### 1. **Registrar Frequência de Servidor - Presente**
```bash
POST http://localhost:8080/api/frequencia-servidores
Content-Type: application/json

{
    "funcionarioId": 1,
    "data": "2025-09-19",
    "status": "P",
    "observacao": "Dia normal de trabalho"
}
```

### 2. **Registrar Falta**
```bash
POST http://localhost:8080/api/frequencia-servidores
Content-Type: application/json

{
    "funcionarioId": 1,
    "data": "2025-09-20",
    "status": "F",
    "observacao": "Falta não justificada"
}
```

### 3. **Registrar Atestado Médico**
```bash
POST http://localhost:8080/api/frequencia-servidores
Content-Type: application/json

{
    "funcionarioId": 1,
    "data": "2025-09-21",
    "status": "A",
    "observacao": "Atestado médico - consulta"
}
```

### 4. **Registrar Licença**
```bash
POST http://localhost:8080/api/frequencia-servidores
Content-Type: application/json

{
    "funcionarioId": 1,
    "data": "2025-09-22",
    "status": "L",
    "observacao": "Licença prêmio"
}
```

### 5. **Registrar Falta Justificada**
```bash
POST http://localhost:8080/api/frequencia-servidores
Content-Type: application/json

{
    "funcionarioId": 1,
    "data": "2025-09-23",
    "status": "FJ",
    "observacao": "Comparecimento ao tribunal"
}
```

## 📊 Consultas e Relatórios

### 6. **Listar Todas as Frequências**
```bash
GET http://localhost:8080/api/frequencia-servidores
```

### 7. **Buscar Frequências por Data Específica**
```bash
GET http://localhost:8080/api/frequencia-servidores/data/2025-09-19
```

### 8. **Buscar Frequências por Período**
```bash
GET http://localhost:8080/api/frequencia-servidores/periodo?dataInicio=2025-09-19&dataFim=2025-09-23
```

### 9. **Buscar Frequências de um Funcionário**
```bash
GET http://localhost:8080/api/frequencia-servidores/funcionario/1
```

### 10. **Buscar Frequências por Status (apenas faltas)**
```bash
GET http://localhost:8080/api/frequencia-servidores/status/F
```

### 11. **Relatório Mensal de um Funcionário**
```bash
GET http://localhost:8080/api/frequencia-servidores/funcionario/1/mensal?mes=9&ano=2025
```

### 12. **Estatísticas de um Funcionário por Período**
```bash
GET http://localhost:8080/api/frequencia-servidores/funcionario/1/estatisticas?dataInicio=2025-09-01&dataFim=2025-09-30
```

### 13. **Estatísticas Gerais por Período**
```bash
GET http://localhost:8080/api/frequencia-servidores/estatisticas?dataInicio=2025-09-01&dataFim=2025-09-30
```

## ✏️ Operações de Edição

### 14. **Atualizar Status de uma Frequência**
```bash
PUT http://localhost:8080/api/frequencia-servidores/1
Content-Type: application/json

{
    "status": "A",
    "observacao": "Atestado médico - atualizado"
}
```

### 15. **Deletar uma Frequência**
```bash
DELETE http://localhost:8080/api/frequencia-servidores/1
```

## 🔍 Validações Esperadas

### ❌ **Erro: Funcionário Obrigatório**
```bash
POST http://localhost:8080/api/frequencia-servidores
Content-Type: application/json

{
    "data": "2025-09-19",
    "status": "P"
}
```
**Resposta**: `400 Bad Request - "Erro: Funcionário é obrigatório"`

### ❌ **Erro: Funcionário Não Encontrado**
```bash
POST http://localhost:8080/api/frequencia-servidores
Content-Type: application/json

{
    "funcionarioId": 999,
    "data": "2025-09-19",
    "status": "P"
}
```
**Resposta**: `400 Bad Request - "Erro: Funcionário não encontrado"`

### ❌ **Erro: Registro Duplicado**
```bash
# Tentar registrar novamente para a mesma data
POST http://localhost:8080/api/frequencia-servidores
Content-Type: application/json

{
    "funcionarioId": 1,
    "data": "2025-09-19",
    "status": "F"
}
```
**Resposta**: `400 Bad Request - "Erro: Já existe registro de frequência para este servidor nesta data"`

## 📱 Testando o Frontend

### **Acessar a Interface**
1. Abra o navegador em `http://localhost:3000` (ou porta do frontend)
2. Clique em **"Freq. Servidores"** no menu lateral
3. Teste as funcionalidades:
   - ➕ **Nova Frequência**: Botão no canto superior direito
   - 🔍 **Filtros**: Use os campos de filtro para buscar
   - ✏️ **Editar**: Clique no ícone de lápis na tabela
   - 🗑️ **Excluir**: Clique no ícone de lixeira na tabela

### **Fluxo de Teste Completo**
1. **Cadastrar Funcionário** (se não existir)
2. **Registrar Frequência** para hoje
3. **Filtrar por Funcionário** 
4. **Editar o Status** da frequência
5. **Buscar por Período** 
6. **Verificar Alertas** de sucesso/erro

## 🎯 Status Codes Esperados

| Operação | Sucesso | Error |
|----------|---------|-------|
| **POST** (Criar) | `201 Created` | `400 Bad Request` |
| **GET** (Listar) | `200 OK` | `404 Not Found` |
| **PUT** (Atualizar) | `200 OK` | `400 Bad Request` |
| **DELETE** (Deletar) | `200 OK` | `404 Not Found` |

## 🔧 Troubleshooting

### **Problema**: Erro 500 Internal Server Error
**Solução**: Verificar se o banco PostgreSQL está rodando e se as tabelas foram criadas

### **Problema**: Erro de CORS no Frontend
**Solução**: Verificar se `@CrossOrigin(origins = "*")` está no controller

### **Problema**: Data não está sendo aceita
**Solução**: Usar formato `YYYY-MM-DD` (ex: `2025-09-19`)

### **Problema**: Frontend não carrega funcionários
**Solução**: Verificar se existe pelo menos um funcionário cadastrado

---

**✅ Todos os testes acima devem funcionar corretamente com a implementação atual!**
