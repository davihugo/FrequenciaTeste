package com.frequenciaTeste.frequenciaTeste.service;

import com.frequenciaTeste.frequenciaTeste.entity.Frequencia;
import com.frequenciaTeste.frequenciaTeste.entity.Funcionario;
import com.frequenciaTeste.frequenciaTeste.repository.FrequenciaRepository;
import com.frequenciaTeste.frequenciaTeste.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
public class FrequenciaService {
    
    @Autowired
    private FrequenciaRepository frequenciaRepository;
    
    @Autowired
    private FuncionarioRepository funcionarioRepository;
    
    // Listar todas as frequências
    public List<Frequencia> listarTodas() {
        return frequenciaRepository.findAll();
    }
    
    // Registrar frequência
    public Frequencia registrarFrequencia(Frequencia frequencia) {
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
        if (frequenciaRepository.existsByFuncionarioAndData(funcionario.get(), frequencia.getData())) {
            throw new RuntimeException("Já existe registro de frequência para este funcionário nesta data");
        }
        
        frequencia.setFuncionario(funcionario.get());
        frequencia.setDataCadastro(LocalDateTime.now());
        frequencia.setDataAlteracao(LocalDateTime.now());
        
        return frequenciaRepository.save(frequencia);
    }
    
    // Atualizar frequência
    public Frequencia atualizarFrequencia(Long id, Frequencia frequenciaAtualizada) {
        Optional<Frequencia> frequenciaExistente = frequenciaRepository.findById(id);
        
        if (frequenciaExistente.isEmpty()) {
            throw new RuntimeException("Registro de frequência não encontrado com ID: " + id);
        }
        
        Frequencia frequencia = frequenciaExistente.get();
        
        // Atualizar campos
        if (frequenciaAtualizada.getStatus() != null) {
            frequencia.setStatus(frequenciaAtualizada.getStatus());
        }
        if (frequenciaAtualizada.getHoraEntrada() != null) {
            frequencia.setHoraEntrada(frequenciaAtualizada.getHoraEntrada());
        }
        if (frequenciaAtualizada.getHoraSaida() != null) {
            frequencia.setHoraSaida(frequenciaAtualizada.getHoraSaida());
        }
        if (frequenciaAtualizada.getHoraAlmocoSaida() != null) {
            frequencia.setHoraAlmocoSaida(frequenciaAtualizada.getHoraAlmocoSaida());
        }
        if (frequenciaAtualizada.getHoraAlmocoRetorno() != null) {
            frequencia.setHoraAlmocoRetorno(frequenciaAtualizada.getHoraAlmocoRetorno());
        }
        if (frequenciaAtualizada.getObservacao() != null) {
            frequencia.setObservacao(frequenciaAtualizada.getObservacao());
        }
        
        frequencia.setDataAlteracao(LocalDateTime.now());
        
        return frequenciaRepository.save(frequencia);
    }
    
    // Buscar frequência por ID
    public Optional<Frequencia> buscarPorId(Long id) {
        return frequenciaRepository.findById(id);
    }
    
    // Buscar frequência por funcionário e data
    public Optional<Frequencia> buscarPorFuncionarioEData(Long funcionarioId, LocalDate data) {
        Optional<Funcionario> funcionario = funcionarioRepository.findById(funcionarioId);
        if (funcionario.isEmpty()) {
            throw new RuntimeException("Funcionário não encontrado");
        }
        
        return frequenciaRepository.findByFuncionarioAndData(funcionario.get(), data);
    }
    
    // Buscar frequências por período
    public List<Frequencia> buscarPorPeriodo(Long funcionarioId, LocalDate dataInicio, LocalDate dataFim) {
        return frequenciaRepository.findByFuncionarioAndPeriodo(funcionarioId, dataInicio, dataFim);
    }
    
    // Buscar frequências por mês e ano
    public List<Frequencia> buscarPorMesAno(Long funcionarioId, int mes, int ano) {
        return frequenciaRepository.findByFuncionarioMesAno(funcionarioId, mes, ano);
    }
    
    // Buscar frequências por data específica (todos os funcionários)
    public List<Frequencia> buscarPorData(LocalDate data) {
        return frequenciaRepository.findByData(data);
    }
    
    // Relatório de frequência mensal
    public Map<String, Object> relatorioFrequenciaMensal(Long funcionarioId, int mes, int ano) {
        List<Frequencia> frequencias = buscarPorMesAno(funcionarioId, mes, ano);
        
        YearMonth yearMonth = YearMonth.of(ano, mes);
        LocalDate dataInicio = yearMonth.atDay(1);
        LocalDate dataFim = yearMonth.atEndOfMonth();
        
        Long presencas = frequenciaRepository.countPresencasByFuncionarioAndPeriodo(funcionarioId, dataInicio, dataFim);
        Long faltas = frequenciaRepository.countFaltasByFuncionarioAndPeriodo(funcionarioId, dataInicio, dataFim);
        Double horasTrabalhadas = frequenciaRepository.sumHorasTrabalhadasByFuncionarioAndPeriodo(funcionarioId, dataInicio, dataFim);
        Double horasExtras = frequenciaRepository.sumHorasExtrasByFuncionarioAndPeriodo(funcionarioId, dataInicio, dataFim);
        
        Map<String, Object> relatorio = new HashMap<>();
        relatorio.put("funcionarioId", funcionarioId);
        relatorio.put("mes", mes);
        relatorio.put("ano", ano);
        relatorio.put("frequencias", frequencias);
        relatorio.put("totalPresencas", presencas);
        relatorio.put("totalFaltas", faltas);
        relatorio.put("totalHorasTrabalhadas", horasTrabalhadas);
        relatorio.put("totalHorasExtras", horasExtras);
        relatorio.put("diasUteis", yearMonth.lengthOfMonth());
        
        // Calcular percentual de presença
        if (yearMonth.lengthOfMonth() > 0) {
            double percentualPresenca = (presencas.doubleValue() / yearMonth.lengthOfMonth()) * 100;
            relatorio.put("percentualPresenca", Math.round(percentualPresenca * 100.0) / 100.0);
        }
        
        return relatorio;
    }
    
    // Relatório por departamento
    public List<Frequencia> relatorioPorDepartamento(String departamento, LocalDate dataInicio, LocalDate dataFim) {
        return frequenciaRepository.findByDepartamentoAndPeriodo(departamento, dataInicio, dataFim);
    }
    
    // Estatísticas gerais de um funcionário
    public Map<String, Object> estatisticasFuncionario(Long funcionarioId, LocalDate dataInicio, LocalDate dataFim) {
        Long presencas = frequenciaRepository.countPresencasByFuncionarioAndPeriodo(funcionarioId, dataInicio, dataFim);
        Long faltas = frequenciaRepository.countFaltasByFuncionarioAndPeriodo(funcionarioId, dataInicio, dataFim);
        Double horasTrabalhadas = frequenciaRepository.sumHorasTrabalhadasByFuncionarioAndPeriodo(funcionarioId, dataInicio, dataFim);
        Double horasExtras = frequenciaRepository.sumHorasExtrasByFuncionarioAndPeriodo(funcionarioId, dataInicio, dataFim);
        
        Map<String, Object> estatisticas = new HashMap<>();
        estatisticas.put("funcionarioId", funcionarioId);
        estatisticas.put("periodo", dataInicio + " a " + dataFim);
        estatisticas.put("totalPresencas", presencas);
        estatisticas.put("totalFaltas", faltas);
        estatisticas.put("totalHorasTrabalhadas", horasTrabalhadas);
        estatisticas.put("totalHorasExtras", horasExtras);
        
        // Média de horas por dia trabalhado
        if (presencas > 0) {
            double mediaHorasPorDia = horasTrabalhadas / presencas;
            estatisticas.put("mediaHorasPorDia", Math.round(mediaHorasPorDia * 100.0) / 100.0);
        }
        
        return estatisticas;
    }
    
    // Deletar frequência
    public void deletarFrequencia(Long id) {
        if (!frequenciaRepository.existsById(id)) {
            throw new RuntimeException("Registro de frequência não encontrado com ID: " + id);
        }
        
        frequenciaRepository.deleteById(id);
    }
    
    // Marcar presença rápida (apenas status presente)
    public Frequencia marcarPresenca(Long funcionarioId, LocalDate data) {
        Optional<Funcionario> funcionario = funcionarioRepository.findById(funcionarioId);
        if (funcionario.isEmpty()) {
            throw new RuntimeException("Funcionário não encontrado");
        }
        
        // Verificar se já existe registro
        Optional<Frequencia> frequenciaExistente = frequenciaRepository.findByFuncionarioAndData(funcionario.get(), data);
        if (frequenciaExistente.isPresent()) {
            Frequencia freq = frequenciaExistente.get();
            freq.setStatus("P");
            freq.setDataAlteracao(LocalDateTime.now());
            return frequenciaRepository.save(freq);
        }
        
        // Criar novo registro
        Frequencia novaFrequencia = new Frequencia(funcionario.get(), data, "P");
        return frequenciaRepository.save(novaFrequencia);
    }
    
    // Marcar falta
    public Frequencia marcarFalta(Long funcionarioId, LocalDate data, String observacao) {
        Optional<Funcionario> funcionario = funcionarioRepository.findById(funcionarioId);
        if (funcionario.isEmpty()) {
            throw new RuntimeException("Funcionário não encontrado");
        }
        
        // Verificar se já existe registro
        Optional<Frequencia> frequenciaExistente = frequenciaRepository.findByFuncionarioAndData(funcionario.get(), data);
        if (frequenciaExistente.isPresent()) {
            Frequencia freq = frequenciaExistente.get();
            freq.setStatus("F");
            freq.setObservacao(observacao);
            freq.setDataAlteracao(LocalDateTime.now());
            return frequenciaRepository.save(freq);
        }
        
        // Criar novo registro
        Frequencia novaFrequencia = new Frequencia(funcionario.get(), data, "F");
        novaFrequencia.setObservacao(observacao);
        return frequenciaRepository.save(novaFrequencia);
    }
}
