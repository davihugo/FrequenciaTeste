package com.frequenciaTeste.frequenciaTeste.service;

import com.frequenciaTeste.frequenciaTeste.entity.FrequenciaServidor;
import com.frequenciaTeste.frequenciaTeste.entity.Funcionario;
import com.frequenciaTeste.frequenciaTeste.repository.FrequenciaServidorRepository;
import com.frequenciaTeste.frequenciaTeste.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class FrequenciaServidorService {
    
    @Autowired
    private FrequenciaServidorRepository frequenciaServidorRepository;
    
    @Autowired
    private FuncionarioRepository funcionarioRepository;
    
    // Registrar frequência de servidor
    public FrequenciaServidor registrarFrequencia(FrequenciaServidor frequencia) {
        // Verificar se funcionário existe - pode vir pelo objeto funcionario ou pelo funcionarioId
        Long funcionarioId = null;

        if (frequencia.getFuncionario() != null && frequencia.getFuncionario().getId() != null) {
            funcionarioId = frequencia.getFuncionario().getId();
        } else if (frequencia.getFuncionarioId() != null) {
            funcionarioId = frequencia.getFuncionarioId();
        }

        if (funcionarioId == null) {
            throw new RuntimeException("Funcionário é obrigatório");
        }

        Optional<Funcionario> funcionario = funcionarioRepository.findById(funcionarioId);
        if (funcionario.isEmpty()) {
            throw new RuntimeException("Funcionário não encontrado");
        }

        // Verificar se já existe registro para esta data
        if (frequenciaServidorRepository.existsByFuncionarioAndData(funcionario.get(), frequencia.getData())) {
            throw new RuntimeException("Já existe registro de frequência para este servidor nesta data");
        }

        frequencia.setFuncionario(funcionario.get());
        frequencia.setDataCadastro(LocalDateTime.now());
        frequencia.setDataAlteracao(LocalDateTime.now());

        return frequenciaServidorRepository.save(frequencia);
    }
    
    // Atualizar frequência de servidor
    public FrequenciaServidor atualizarFrequencia(Long id, FrequenciaServidor frequenciaAtualizada) {
        Optional<FrequenciaServidor> frequenciaExistente = frequenciaServidorRepository.findById(id);
        
        if (frequenciaExistente.isEmpty()) {
            throw new RuntimeException("Frequência não encontrada com ID: " + id);
        }
        
        FrequenciaServidor frequencia = frequenciaExistente.get();
        
        // Atualizar campos permitidos
        if (frequenciaAtualizada.getStatus() != null) {
            frequencia.setStatus(frequenciaAtualizada.getStatus());
        }
        
        if (frequenciaAtualizada.getObservacao() != null) {
            frequencia.setObservacao(frequenciaAtualizada.getObservacao());
        }
        
        frequencia.setDataAlteracao(LocalDateTime.now());
        
        return frequenciaServidorRepository.save(frequencia);
    }
    
    // Buscar frequência por ID
    public Optional<FrequenciaServidor> buscarPorId(Long id) {
        return frequenciaServidorRepository.findById(id);
    }
    
    // Listar todas as frequências
    public List<FrequenciaServidor> listarTodas() {
        return frequenciaServidorRepository.findAll();
    }
    
    // Buscar frequências por período
    public List<FrequenciaServidor> buscarPorPeriodo(LocalDate dataInicio, LocalDate dataFim) {
        return frequenciaServidorRepository.findByDataBetweenOrderByDataDesc(dataInicio, dataFim);
    }
    
    // Buscar frequências por data específica
    public List<FrequenciaServidor> buscarPorData(LocalDate data) {
        return frequenciaServidorRepository.findByDataOrderByFuncionarioNome(data);
    }
    
    // Buscar frequências de um funcionário
    public List<FrequenciaServidor> buscarPorFuncionario(Long funcionarioId) {
        Optional<Funcionario> funcionario = funcionarioRepository.findById(funcionarioId);
        if (funcionario.isEmpty()) {
            throw new RuntimeException("Funcionário não encontrado");
        }
        
        return frequenciaServidorRepository.findByFuncionarioOrderByDataDesc(funcionario.get());
    }
    
    // Buscar frequências de um funcionário por período
    public List<FrequenciaServidor> buscarPorFuncionarioEPeriodo(Long funcionarioId, LocalDate dataInicio, LocalDate dataFim) {
        Optional<Funcionario> funcionario = funcionarioRepository.findById(funcionarioId);
        if (funcionario.isEmpty()) {
            throw new RuntimeException("Funcionário não encontrado");
        }
        
        return frequenciaServidorRepository.findByFuncionarioAndDataBetweenOrderByDataDesc(
            funcionario.get(), dataInicio, dataFim);
    }
    
    // Relatório mensal de um funcionário
    public List<FrequenciaServidor> relatorioMensal(Long funcionarioId, int mes, int ano) {
        Optional<Funcionario> funcionario = funcionarioRepository.findById(funcionarioId);
        if (funcionario.isEmpty()) {
            throw new RuntimeException("Funcionário não encontrado");
        }
        
        return frequenciaServidorRepository.findByFuncionarioAndMesAno(funcionario.get(), mes, ano);
    }
    
    // Estatísticas de um funcionário por período
    public Map<String, Object> estatisticasFuncionario(Long funcionarioId, LocalDate dataInicio, LocalDate dataFim) {
        Optional<Funcionario> funcionario = funcionarioRepository.findById(funcionarioId);
        if (funcionario.isEmpty()) {
            throw new RuntimeException("Funcionário não encontrado");
        }
        
        List<Object[]> estatisticas = frequenciaServidorRepository.getEstatisticasByFuncionarioAndPeriodo(
            funcionario.get(), dataInicio, dataFim);
        
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("funcionario", funcionario.get().getNome());
        resultado.put("periodo", dataInicio + " a " + dataFim);
        
        Map<String, Long> contadores = new HashMap<>();
        contadores.put("P", 0L); // Presente
        contadores.put("F", 0L); // Falta
        contadores.put("A", 0L); // Atestado
        contadores.put("L", 0L); // Licença
        contadores.put("FJ", 0L); // Falta Justificada
        
        for (Object[] stat : estatisticas) {
            String status = (String) stat[0];
            Long count = (Long) stat[1];
            contadores.put(status, count);
        }
        
        resultado.put("estatisticas", contadores);
        
        // Calcular totais
        long totalDias = contadores.values().stream().mapToLong(Long::longValue).sum();
        resultado.put("totalDias", totalDias);
        
        return resultado;
    }
    
    // Buscar frequências por status
    public List<FrequenciaServidor> buscarPorStatus(String status) {
        return frequenciaServidorRepository.findByStatusOrderByDataDesc(status);
    }
    
    // Deletar frequência
    public void deletarFrequencia(Long id) {
        if (!frequenciaServidorRepository.existsById(id)) {
            throw new RuntimeException("Frequência não encontrada com ID: " + id);
        }
        
        frequenciaServidorRepository.deleteById(id);
    }
    
    // Buscar últimas frequências (para dashboard)
    public List<FrequenciaServidor> buscarUltimasFrequencias() {
        return frequenciaServidorRepository.findTop10ByOrderByDataAlteracaoDesc();
    }
    
    // Estatísticas gerais por período
    public Map<String, Object> estatisticasGerais(LocalDate dataInicio, LocalDate dataFim) {
        Map<String, Object> resultado = new HashMap<>();
        
        Long presentes = frequenciaServidorRepository.countByStatusAndDataBetween("P", dataInicio, dataFim);
        Long faltas = frequenciaServidorRepository.countByStatusAndDataBetween("F", dataInicio, dataFim);
        Long atestados = frequenciaServidorRepository.countByStatusAndDataBetween("A", dataInicio, dataFim);
        Long licencas = frequenciaServidorRepository.countByStatusAndDataBetween("L", dataInicio, dataFim);
        Long faltasJustificadas = frequenciaServidorRepository.countByStatusAndDataBetween("FJ", dataInicio, dataFim);
        
        resultado.put("periodo", dataInicio + " a " + dataFim);
        resultado.put("presentes", presentes);
        resultado.put("faltas", faltas);
        resultado.put("atestados", atestados);
        resultado.put("licencas", licencas);
        resultado.put("faltasJustificadas", faltasJustificadas);
        resultado.put("total", presentes + faltas + atestados + licencas + faltasJustificadas);
        
        return resultado;
    }
    
    // Buscar grade mensal para lançamento em lote
    public Map<String, Object> buscarGradeMensal(int mes, int ano) {
        // Validar mês e ano
        if (mes < 1 || mes > 12) {
            throw new RuntimeException("Mês deve estar entre 1 e 12");
        }
        if (ano < 2020 || ano > 2030) {
            throw new RuntimeException("Ano deve estar entre 2020 e 2030");
        }
        
        // Calcular primeiro e último dia do mês
        YearMonth yearMonth = YearMonth.of(ano, mes);
        LocalDate primeiroDia = yearMonth.atDay(1);
        LocalDate ultimoDia = yearMonth.atEndOfMonth();
        
        // Buscar todos os funcionários ativos
        List<Funcionario> funcionarios = funcionarioRepository.findByAtivoTrue();
        
        // Buscar todas as frequências do mês
        List<FrequenciaServidor> frequenciasDoMes = frequenciaServidorRepository
            .findByDataBetweenOrderByDataDesc(primeiroDia, ultimoDia);
        
        // Organizar frequências por funcionário e data
        Map<String, Map<String, FrequenciaServidor>> frequenciasPorFuncionarioEData = new HashMap<>();
        
        for (FrequenciaServidor freq : frequenciasDoMes) {
            String funcionarioId = freq.getFuncionario().getId().toString();
            String data = freq.getData().toString();
            
            frequenciasPorFuncionarioEData
                .computeIfAbsent(funcionarioId, k -> new HashMap<>())
                .put(data, freq);
        }
        
        // Gerar lista de dias do mês
        List<LocalDate> diasDoMes = new ArrayList<>();
        for (int dia = 1; dia <= yearMonth.lengthOfMonth(); dia++) {
            diasDoMes.add(yearMonth.atDay(dia));
        }
        
        // Montar resultado
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("mes", mes);
        resultado.put("ano", ano);
        resultado.put("diasDoMes", diasDoMes);
        resultado.put("funcionarios", funcionarios);
        resultado.put("frequencias", frequenciasPorFuncionarioEData);
        resultado.put("totalDias", yearMonth.lengthOfMonth());
        
        return resultado;
    }
    
    // Salvar frequências em lote
    public List<FrequenciaServidor> salvarFrequenciasLote(List<FrequenciaServidor> frequencias) {
        List<FrequenciaServidor> frequenciasSalvas = new ArrayList<>();
        
        for (FrequenciaServidor frequencia : frequencias) {
            try {
                // Verificar se funcionário existe
                Long funcionarioId = null;
                if (frequencia.getFuncionario() != null && frequencia.getFuncionario().getId() != null) {
                    funcionarioId = frequencia.getFuncionario().getId();
                } else if (frequencia.getFuncionarioId() != null) {
                    funcionarioId = frequencia.getFuncionarioId();
                }
                
                if (funcionarioId == null) {
                    continue; // Pular registros sem funcionário
                }
                
                Optional<Funcionario> funcionario = funcionarioRepository.findById(funcionarioId);
                if (funcionario.isEmpty()) {
                    continue; // Pular se funcionário não existe
                }
                
                // Verificar se já existe registro para esta data
                Optional<FrequenciaServidor> existente = frequenciaServidorRepository
                    .findByFuncionarioAndData(funcionario.get(), frequencia.getData());
                
                if (existente.isPresent()) {
                    // Atualizar registro existente
                    FrequenciaServidor freq = existente.get();
                    freq.setStatus(frequencia.getStatus());
                    freq.setObservacao(frequencia.getObservacao());
                    freq.setDataAlteracao(LocalDateTime.now());
                    frequenciasSalvas.add(frequenciaServidorRepository.save(freq));
                } else {
                    // Criar novo registro
                    frequencia.setFuncionario(funcionario.get());
                    frequencia.setDataCadastro(LocalDateTime.now());
                    frequencia.setDataAlteracao(LocalDateTime.now());
                    frequenciasSalvas.add(frequenciaServidorRepository.save(frequencia));
                }
                
            } catch (Exception e) {
                System.err.println("Erro ao salvar frequência: " + e.getMessage());
                // Continuar com os próximos registros
            }
        }
        
        return frequenciasSalvas;
    }
    
    // Relatório mensal de frequência de servidores
    public Map<String, Object> relatorioMensal(int mes, int ano) {
        // Validar mês e ano
        if (mes < 1 || mes > 12) {
            throw new RuntimeException("Mês deve estar entre 1 e 12");
        }
        if (ano < 2020 || ano > 2030) {
            throw new RuntimeException("Ano deve estar entre 2020 e 2030");
        }
        
        // Calcular primeiro e último dia do mês
        YearMonth yearMonth = YearMonth.of(ano, mes);
        LocalDate primeiroDia = yearMonth.atDay(1);
        LocalDate ultimoDia = yearMonth.atEndOfMonth();
        
        // Buscar todos os funcionários ativos
        List<Funcionario> funcionarios = funcionarioRepository.findByAtivoTrue();
        
        // Buscar todas as frequências do mês
        List<FrequenciaServidor> frequenciasDoMes = frequenciaServidorRepository
            .findByDataBetweenOrderByDataDesc(primeiroDia, ultimoDia);
        
        // Agrupar frequências por funcionário
        Map<Long, List<FrequenciaServidor>> frequenciasPorFuncionario = frequenciasDoMes.stream()
            .collect(Collectors.groupingBy(f -> f.getFuncionario().getId()));
        
        // Calcular estatísticas por funcionário
        List<Map<String, Object>> dadosRelatorio = new ArrayList<>();
        
        for (Funcionario funcionario : funcionarios) {
            List<FrequenciaServidor> frequenciasFuncionario = 
                frequenciasPorFuncionario.getOrDefault(funcionario.getId(), new ArrayList<>());
            
            // Contar por status
            Map<String, Long> contagemStatus = frequenciasFuncionario.stream()
                .collect(Collectors.groupingBy(FrequenciaServidor::getStatus, Collectors.counting()));
            
            int presencas = contagemStatus.getOrDefault("P", 0L).intValue();
            int faltas = contagemStatus.getOrDefault("F", 0L).intValue();
            int atestados = contagemStatus.getOrDefault("A", 0L).intValue();
            int licencas = contagemStatus.getOrDefault("L", 0L).intValue();
            int faltasJustificadas = contagemStatus.getOrDefault("FJ", 0L).intValue();
            
            int totalDias = yearMonth.lengthOfMonth();
            double percentualPresenca = totalDias > 0 ? (presencas * 100.0) / totalDias : 0.0;
            
            Map<String, Object> dadosFuncionario = new HashMap<>();
            dadosFuncionario.put("funcionario", funcionario.getNome());
            dadosFuncionario.put("funcionarioId", funcionario.getId());
            dadosFuncionario.put("departamento", funcionario.getDepartamento());
            dadosFuncionario.put("presencas", presencas);
            dadosFuncionario.put("faltas", faltas);
            dadosFuncionario.put("atestados", atestados);
            dadosFuncionario.put("licencas", licencas);
            dadosFuncionario.put("faltasJustificadas", faltasJustificadas);
            dadosFuncionario.put("totalDias", totalDias);
            dadosFuncionario.put("percentual", Math.round(percentualPresenca * 100.0) / 100.0);
            
            dadosRelatorio.add(dadosFuncionario);
        }
        
        // Calcular estatísticas gerais
        double mediaPresenca = dadosRelatorio.stream()
            .mapToDouble(d -> (Double) d.get("percentual"))
            .average()
            .orElse(0.0);
        
        int totalFuncionarios = funcionarios.size();
        long funcionariosBaixaPresenca = dadosRelatorio.stream()
            .filter(d -> (Double) d.get("percentual") < 85.0)
            .count();
        
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("mes", mes);
        resultado.put("ano", ano);
        resultado.put("totalFuncionarios", totalFuncionarios);
        resultado.put("mediaPresenca", Math.round(mediaPresenca * 100.0) / 100.0);
        resultado.put("funcionariosBaixaPresenca", funcionariosBaixaPresenca);
        resultado.put("dados", dadosRelatorio);
        
        return resultado;
    }
    
    // Relatório por período
    public Map<String, Object> relatorioPorPeriodo(LocalDate dataInicio, LocalDate dataFim) {
        if (dataInicio.isAfter(dataFim)) {
            throw new RuntimeException("Data de início não pode ser posterior à data fim");
        }
        
        // Buscar frequências do período
        List<FrequenciaServidor> frequencias = frequenciaServidorRepository
            .findByDataBetweenOrderByDataDesc(dataInicio, dataFim);
        
        // Agrupar por funcionário
        Map<Long, List<FrequenciaServidor>> frequenciasPorFuncionario = frequencias.stream()
            .collect(Collectors.groupingBy(f -> f.getFuncionario().getId()));
        
        List<Map<String, Object>> dadosRelatorio = new ArrayList<>();
        
        for (Map.Entry<Long, List<FrequenciaServidor>> entry : frequenciasPorFuncionario.entrySet()) {
            List<FrequenciaServidor> frequenciasFuncionario = entry.getValue();
            Funcionario funcionario = frequenciasFuncionario.get(0).getFuncionario();
            
            // Contar por status
            Map<String, Long> contagemStatus = frequenciasFuncionario.stream()
                .collect(Collectors.groupingBy(FrequenciaServidor::getStatus, Collectors.counting()));
            
            Map<String, Object> dadosFuncionario = new HashMap<>();
            dadosFuncionario.put("funcionario", funcionario.getNome());
            dadosFuncionario.put("departamento", funcionario.getDepartamento());
            dadosFuncionario.put("presencas", contagemStatus.getOrDefault("P", 0L));
            dadosFuncionario.put("faltas", contagemStatus.getOrDefault("F", 0L));
            dadosFuncionario.put("atestados", contagemStatus.getOrDefault("A", 0L));
            dadosFuncionario.put("licencas", contagemStatus.getOrDefault("L", 0L));
            dadosFuncionario.put("faltasJustificadas", contagemStatus.getOrDefault("FJ", 0L));
            dadosFuncionario.put("totalRegistros", frequenciasFuncionario.size());
            
            dadosRelatorio.add(dadosFuncionario);
        }
        
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("dataInicio", dataInicio);
        resultado.put("dataFim", dataFim);
        resultado.put("totalRegistros", frequencias.size());
        resultado.put("dados", dadosRelatorio);
        
        return resultado;
    }
    
    // Relatório por funcionário específico
    public Map<String, Object> relatorioPorFuncionario(Long funcionarioId, LocalDate dataInicio, LocalDate dataFim) {
        Optional<Funcionario> funcionarioOpt = funcionarioRepository.findById(funcionarioId);
        if (funcionarioOpt.isEmpty()) {
            throw new RuntimeException("Funcionário não encontrado");
        }
        
        Funcionario funcionario = funcionarioOpt.get();
        
        List<FrequenciaServidor> frequencias = frequenciaServidorRepository
            .findByFuncionarioAndDataBetweenOrderByDataDesc(funcionario, dataInicio, dataFim);
        
        // Contar por status
        Map<String, Long> contagemStatus = frequencias.stream()
            .collect(Collectors.groupingBy(FrequenciaServidor::getStatus, Collectors.counting()));
        
        // Agrupar por mês para análise temporal
        Map<String, List<FrequenciaServidor>> frequenciasPorMes = frequencias.stream()
            .collect(Collectors.groupingBy(f -> 
                f.getData().getYear() + "-" + String.format("%02d", f.getData().getMonthValue())
            ));
        
        List<Map<String, Object>> dadosMensais = new ArrayList<>();
        for (Map.Entry<String, List<FrequenciaServidor>> entry : frequenciasPorMes.entrySet()) {
            List<FrequenciaServidor> frequenciasMes = entry.getValue();
            Map<String, Long> contagemMes = frequenciasMes.stream()
                .collect(Collectors.groupingBy(FrequenciaServidor::getStatus, Collectors.counting()));
            
            Map<String, Object> dadosMes = new HashMap<>();
            dadosMes.put("periodo", entry.getKey());
            dadosMes.put("presencas", contagemMes.getOrDefault("P", 0L));
            dadosMes.put("faltas", contagemMes.getOrDefault("F", 0L));
            dadosMes.put("atestados", contagemMes.getOrDefault("A", 0L));
            dadosMes.put("licencas", contagemMes.getOrDefault("L", 0L));
            dadosMes.put("faltasJustificadas", contagemMes.getOrDefault("FJ", 0L));
            
            dadosMensais.add(dadosMes);
        }
        
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("funcionario", funcionario);
        resultado.put("dataInicio", dataInicio);
        resultado.put("dataFim", dataFim);
        resultado.put("totalRegistros", frequencias.size());
        resultado.put("resumoGeral", contagemStatus);
        resultado.put("dadosMensais", dadosMensais);
        resultado.put("frequencias", frequencias);
        
        return resultado;
    }
}
