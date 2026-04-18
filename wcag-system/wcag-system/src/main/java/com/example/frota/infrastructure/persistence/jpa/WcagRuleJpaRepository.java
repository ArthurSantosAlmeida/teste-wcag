package com.example.frota.infrastructure.persistence.jpa;

import com.example.frota.domain.entity.WcagRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WcagRuleJpaRepository extends JpaRepository<WcagRule, Long> {
}
