package com.example.frota.domain.repository;

import com.example.frota.domain.entity.WcagRule;

import java.util.List;
import java.util.Optional;

public interface WcagRuleRepository {
    List<WcagRule> findAll();
    Optional<WcagRule> findById(Long id);
    WcagRule save(WcagRule rule);
    void deleteById(Long id);
    boolean existsById(Long id);
}
