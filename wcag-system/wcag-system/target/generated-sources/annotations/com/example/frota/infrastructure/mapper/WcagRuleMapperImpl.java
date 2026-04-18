package com.example.frota.infrastructure.mapper;

import com.example.frota.application.dto.WcagRuleDTO;
import com.example.frota.domain.entity.WcagRule;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-17T23:40:45-0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class WcagRuleMapperImpl implements WcagRuleMapper {

    @Override
    public WcagRuleDTO toDTO(WcagRule entity) {
        if ( entity == null ) {
            return null;
        }

        WcagRuleDTO.WcagRuleDTOBuilder wcagRuleDTO = WcagRuleDTO.builder();

        wcagRuleDTO.criterionNumber( entity.getCriterionNumber() );
        wcagRuleDTO.description( entity.getDescription() );
        wcagRuleDTO.guideline( entity.getGuideline() );
        wcagRuleDTO.howToMeet( entity.getHowToMeet() );
        wcagRuleDTO.id( entity.getId() );
        wcagRuleDTO.level( entity.getLevel() );
        wcagRuleDTO.principle( entity.getPrinciple() );
        wcagRuleDTO.title( entity.getTitle() );

        return wcagRuleDTO.build();
    }

    @Override
    public WcagRule toEntity(WcagRuleDTO dto) {
        if ( dto == null ) {
            return null;
        }

        WcagRule.WcagRuleBuilder wcagRule = WcagRule.builder();

        wcagRule.criterionNumber( dto.getCriterionNumber() );
        wcagRule.description( dto.getDescription() );
        wcagRule.guideline( dto.getGuideline() );
        wcagRule.howToMeet( dto.getHowToMeet() );
        wcagRule.id( dto.getId() );
        wcagRule.level( dto.getLevel() );
        wcagRule.principle( dto.getPrinciple() );
        wcagRule.title( dto.getTitle() );

        return wcagRule.build();
    }
}
