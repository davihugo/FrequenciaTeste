# 📋 Sistema de Frequência de Servidores

## 🎯 Visão Geral

O sistema agora possui **duas seções distintas** para controle de frequência, cada uma com sua própria lógica e finalidade:

### 1. **Frequências** (Sistema de Ponto)
- **Finalidade**: Controle detalhado de horários de trabalho
- **Características**:
  - ⏰ Registra horários específicos (entrada, saída, almoço)
  - 📊 Calcula horas trabalhadas automaticamente
  - 🎯 Focado em controle de jornada de trabalho
  - 📅 Permite múltiplas marcações por dia

### 2. **Frequência Servidores** (Sistema Simplificado)
- **Finalidade**: Controle simples de presença por dia
- **Características**:
  - 📅 Registra apenas o status do dia (sem horários)
  - ✅ Status possíveis: Presente, Falta, Atestado, Licença, Falta Justificada
  - 🎯 Focado em controle de presença/ausência
  - 📝 Um registro por funcionário por dia

---

## 🏗️ Arquitetura Backend

### **Entidade FrequenciaServidor**
```java
@Entity
@Table(name = "frequencia_servidor")
public class FrequenciaServidor {
    private Long id;
    private Funcionario funcionario;
    private LocalDate data;
    private String status; // P, F, A, L, FJ
    private String observacao;
    private LocalDateTime dataCadastro;
    private LocalDateTime dataAlteracao;
}
```

### **Status Disponíveis**
| Código | Descrição | Badge |
|--------|-----------|-------|
| `P` | Presente | 🟢 Verde |
| `F` | Falta | 🔴 Vermelho |
| `A` | Atestado | 🟡 Amarelo |
| `L` | Licença | 🔵 Azul |
| `FJ` | Falta Justificada | ⚫ Cinza |

### **Endpoints da API**
```
POST   /api/frequencia-servidores              # Registrar frequência
GET    /api/frequencia-servidores              # Listar todas
GET    /api/frequencia-servidores/{id}         # Buscar por ID
GET    /api/frequencia-servidores/data/{data}  # Buscar por data
GET    /api/frequencia-servidores/periodo      # Buscar por período
GET    /api/frequencia-servidores/funcionario/{id} # Buscar por funcionário
PUT    /api/frequencia-servidores/{id}         # Atualizar
DELETE /api/frequencia-servidores/{id}         # Deletar
```

---

## 🎨 Interface Frontend

### **Página FrequenciaServidores.vue**
- **Localização**: `/frequencia-servidores`
- **Funcionalidades**:
  - 📝 Cadastro de frequência por dia
  - 🔍 Filtros por funcionário, período e status
  - ✏️ Edição de registros existentes
  - 🗑️ Exclusão de registros
  - 📊 Visualização em tabela

### **Formulário de Cadastro**
```vue
<form>
  <select>Funcionário *</select>
  <input type="date">Data *</input>
  <select>Status *</select>
  <textarea>Observação</textarea>
</form>
```

### **Filtros Disponíveis**
- 👤 **Funcionário**: Filtrar por funcionário específico
- 📅 **Período**: Data início e fim
- 🏷️ **Status**: Filtrar por tipo de frequência
- 🔍 **Busca Combinada**: Múltiplos filtros simultaneamente

---

## 🚀 Como Usar

### **1. Registrar Frequência de Servidor**
1. Acesse **Freq. Servidores** no menu
2. Clique em **Nova Frequência**
3. Selecione o **Funcionário**
4. Escolha a **Data**
5. Defina o **Status** (P, F, A, L, FJ)
6. Adicione **Observação** (opcional)
7. Clique em **Salvar**

### **2. Consultar Frequências**
- **Por Data**: Veja todos os registros de um dia específico
- **Por Funcionário**: Histórico completo de um servidor
- **Por Período**: Relatório de um intervalo de datas
- **Por Status**: Filtrar apenas faltas, atestados, etc.

### **3. Editar Registros**
- Clique no ícone ✏️ na linha desejada
- Modifique **Status** ou **Observação**
- **Funcionário** e **Data** não podem ser alterados

### **4. Excluir Registros**
- Clique no ícone 🗑️ na linha desejada
- Confirme a exclusão

---

## 📊 Relatórios e Estatísticas

### **Endpoints de Relatórios**
```
GET /api/frequencia-servidores/funcionario/{id}/mensal
GET /api/frequencia-servidores/funcionario/{id}/estatisticas
GET /api/frequencia-servidores/estatisticas
GET /api/frequencia-servidores/ultimas
```

### **Dados Estatísticos**
```json
{
  "funcionario": "João Silva",
  "periodo": "2025-01-01 a 2025-01-31",
  "estatisticas": {
    "P": 20,   // Dias presentes
    "F": 2,    // Faltas
    "A": 1,    // Atestados
    "L": 0,    // Licenças
    "FJ": 1    // Faltas justificadas
  },
  "totalDias": 24
}
```

---

## 🔄 Diferenças Principais

| Aspecto | Frequências (Ponto) | Freq. Servidores |
|---------|---------------------|------------------|
| **Foco** | Controle de horários | Controle de presença |
| **Dados** | Hora entrada/saída | Apenas status do dia |
| **Complexidade** | Alta | Baixa |
| **Uso** | Empresas com jornada fixa | Órgãos públicos |
| **Cálculos** | Horas trabalhadas | Dias trabalhados |
| **Registros** | Múltiplos por dia | Um por dia |

---

## 🛠️ Tecnologias Utilizadas

### **Backend**
- ☕ **Java 17** + Spring Boot
- 🗃️ **PostgreSQL** (banco de dados)
- 🔄 **JPA/Hibernate** (ORM)
- 🌐 **REST API** (comunicação)

### **Frontend**
- 🖼️ **Vue.js 3** (Composition API)
- 🎨 **CSS Custom Properties** (estilização)
- 📡 **Axios** (requisições HTTP)
- 🧭 **Vue Router** (navegação)
- 🎯 **Heroicons** (ícones)

---

## 📝 Exemplos de Uso

### **Registrar Presença**
```json
POST /api/frequencia-servidores
{
  "funcionarioId": 1,
  "data": "2025-09-19",
  "status": "P",
  "observacao": "Dia normal de trabalho"
}
```

### **Registrar Falta**
```json
POST /api/frequencia-servidores
{
  "funcionarioId": 1,
  "data": "2025-09-20",
  "status": "F",
  "observacao": "Falta não justificada"
}
```

### **Registrar Atestado**
```json
POST /api/frequencia-servidores
{
  "funcionarioId": 1,
  "data": "2025-09-21",
  "status": "A",
  "observacao": "Atestado médico - 1 dia"
}
```

---

## ✅ Status da Implementação

- ✅ **Backend Completo**: Entidade, Repository, Service, Controller
- ✅ **Frontend Completo**: Página, Rotas, Serviços API
- ✅ **Navegação**: Menu atualizado com nova seção
- ✅ **Validações**: Regras de negócio implementadas
- ✅ **Responsivo**: Interface adaptável a mobile
- ✅ **Alertas**: Sistema de feedback para usuário

**🎉 A seção "Frequência Servidores" está totalmente funcional e pronta para uso!**
