package com.example.frota.application.service.impl;

import com.example.frota.application.dto.WcagRuleDTO;
import com.example.frota.application.service.WcagRuleService;
import com.example.frota.domain.entity.WcagRule;
import com.example.frota.domain.exception.ResourceNotFoundException;
import com.example.frota.domain.repository.WcagRuleRepository;
import com.example.frota.infrastructure.mapper.WcagRuleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WcagRuleServiceImpl implements WcagRuleService {

    private final WcagRuleRepository repository;
    private final WcagRuleMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<WcagRuleDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public WcagRuleDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Regra WCAG não encontrada com ID: " + id));
    }

    @Override
    @Transactional
    public WcagRuleDTO save(WcagRuleDTO dto) {
        WcagRule entity = mapper.toEntity(dto);
        return mapper.toDTO(repository.save(entity));
    }

    @Override
    @Transactional
    public WcagRuleDTO update(Long id, WcagRuleDTO dto) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Regra WCAG não encontrada com ID: " + id);
        }
        dto.setId(id);
        WcagRule entity = mapper.toEntity(dto);
        return mapper.toDTO(repository.save(entity));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Regra WCAG não encontrada com ID: " + id);
        }
        repository.deleteById(id);
    }
}
