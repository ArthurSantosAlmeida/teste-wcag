package com.example.frota.infrastructure.persistence.adapter;

import com.example.frota.domain.entity.WcagRule;
import com.example.frota.domain.repository.WcagRuleRepository;
import com.example.frota.infrastructure.persistence.jpa.WcagRuleJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class WcagRuleRepositoryAdapter implements WcagRuleRepository {

    private final WcagRuleJpaRepository jpaRepository;

    @Override
    public List<WcagRule> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Optional<WcagRule> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public WcagRule save(WcagRule rule) {
        return jpaRepository.save(rule);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }
}
