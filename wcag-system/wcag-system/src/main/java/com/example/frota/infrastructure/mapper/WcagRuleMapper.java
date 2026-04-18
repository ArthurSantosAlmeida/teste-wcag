package com.example.frota.infrastructure.mapper;

import com.example.frota.application.dto.WcagRuleDTO;
import com.example.frota.domain.entity.WcagRule;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface WcagRuleMapper {
    WcagRuleDTO toDTO(WcagRule entity);
    WcagRule toEntity(WcagRuleDTO dto);
}
