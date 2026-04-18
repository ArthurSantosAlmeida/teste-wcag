package com.example.frota.application.service;

import com.example.frota.application.dto.WcagRuleDTO;

import java.util.List;

public interface WcagRuleService {
    List<WcagRuleDTO> findAll();
    WcagRuleDTO findById(Long id);
    WcagRuleDTO save(WcagRuleDTO dto);
    WcagRuleDTO update(Long id, WcagRuleDTO dto);
    void deleteById(Long id);
}
