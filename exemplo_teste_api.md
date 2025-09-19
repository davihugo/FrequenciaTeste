# Teste da API de Frequência - Correção Aplicada

## Problema Identificado
O erro "Funcionário é obrigatório" ocorria porque:
1. A entidade `Frequencia` tinha o campo `funcionario` marcado com `@JsonIgnore`
2. Isso impedia a deserialização do funcionário no JSON
3. O service verificava se `funcionario` era null e lançava a exceção

## Correção Implementada
1. **Adicionado campo transiente `funcionarioId`** na entidade `Frequencia`
2. **Modificado o service** para aceitar tanto `funcionario.id` quanto `funcionarioId`
3. **Mantida compatibilidade** com ambos os formatos de JSON

## Como Testar

### 1. Primeiro, cadastre um funcionário com data de admissão:
```bash
POST http://localhost:8080/api/funcionarios
Content-Type: application/json

{
    "nome": "João Silva",
    "matricula": "12345",
    "cargo": "Desenvolvedor",
    "departamento": "TI",
    "email": "joao.silva@empresa.com",
    "dataAdmissao": "2024-01-15"
}
```

### 2. Liste os funcionários disponíveis:
```bash
GET http://localhost:8080/api/funcionarios
```

### 3. Registre uma frequência usando o novo formato (com funcionarioId):
```bash
POST http://localhost:8080/api/frequencias
Content-Type: application/json

{
    "funcionarioId": 1,
    "data": "2025-09-18",
    "status": "P",
    "horaEntrada": "08:00:00",
    "horaSaida": "17:00:00",
    "horaAlmocoSaida": "12:00:00",
    "horaAlmocoRetorno": "13:00:00",
    "observacao": "Dia normal de trabalho"
}
```

### 4. Exemplos de outros registros:

#### Marcar Falta:
```bash
POST http://localhost:8080/api/frequencias
Content-Type: application/json

{
    "funcionarioId": 1,
    "data": "2025-09-19",
    "status": "F",
    "observacao": "Falta médica"
}
```

#### Marcar Atestado:
```bash
POST http://localhost:8080/api/frequencias
Content-Type: application/json

{
    "funcionarioId": 1,
    "data": "2025-09-20",
    "status": "A",
    "observacao": "Atestado médico"
}
```

### 5. Verificar se o registro foi criado:
```bash
GET http://localhost:8080/api/frequencias/funcionario/1/data/2025-09-18
```

## Formatos JSON Suportados

### Formato Novo (Recomendado):
```json
{
    "funcionarioId": 1,
    "data": "2025-09-18",
    "status": "P"
}
```

### Formato Antigo (Ainda Funciona):
```json
{
    "funcionario": {"id": 1},
    "data": "2025-09-18",
    "status": "P"
}
```

## Status Possíveis:
- `P` - Presente
- `F` - Faltou
- `A` - Atestado
- `L` - Licença
- `FJ` - Falta Justificada

## Campos Opcionais:
- `horaEntrada`
- `horaSaida`
- `horaAlmocoSaida`
- `horaAlmocoRetorno`
- `observacao`

Os campos `horasTrabalhadas` e `horasExtras` são calculados automaticamente quando as horas de entrada e saída são informadas.
