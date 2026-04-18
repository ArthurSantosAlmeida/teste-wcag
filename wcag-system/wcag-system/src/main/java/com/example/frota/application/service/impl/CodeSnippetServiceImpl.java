package com.example.frota.application.service.impl;

import com.example.frota.application.dto.CodeSnippetDTO;
import com.example.frota.application.service.CodeSnippetService;
import com.example.frota.domain.entity.CodeSnippet;
import com.example.frota.domain.entity.WcagRule;
import com.example.frota.domain.exception.ResourceNotFoundException;
import com.example.frota.domain.repository.CodeSnippetRepository;
import com.example.frota.domain.repository.WcagRuleRepository;
import com.example.frota.infrastructure.mapper.CodeSnippetMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CodeSnippetServiceImpl implements CodeSnippetService {

    private final CodeSnippetRepository repository;
    private final WcagRuleRepository wcagRuleRepository;
    private final CodeSnippetMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<CodeSnippetDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public CodeSnippetDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Trecho de código não encontrado com ID: " + id));
    }

    @Override
    @Transactional
    public CodeSnippetDTO save(CodeSnippetDTO dto) {
        CodeSnippet entity = mapper.toEntity(dto);
        associateWcagRule(entity, dto.getWcagRuleId());
        return mapper.toDTO(repository.save(entity));
    }

    @Override
    @Transactional
    public CodeSnippetDTO update(Long id, CodeSnippetDTO dto) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Trecho de código não encontrado com ID: " + id);
        }
        dto.setId(id);
        CodeSnippet entity = mapper.toEntity(dto);
        associateWcagRule(entity, dto.getWcagRuleId());
        return mapper.toDTO(repository.save(entity));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Trecho de código não encontrado com ID: " + id);
        }
        repository.deleteById(id);
    }

    private void associateWcagRule(CodeSnippet entity, Long wcagRuleId) {
        if (wcagRuleId != null) {
            WcagRule rule = wcagRuleRepository.findById(wcagRuleId)
                    .orElseThrow(() -> new ResourceNotFoundException("Regra WCAG não encontrada com ID: " + wcagRuleId));
            entity.setWcagRule(rule);
        } else {
            entity.setWcagRule(null);
        }
    }
}
