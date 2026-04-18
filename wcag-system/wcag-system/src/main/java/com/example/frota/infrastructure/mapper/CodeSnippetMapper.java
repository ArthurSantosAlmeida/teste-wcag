package com.example.frota.infrastructure.mapper;

import com.example.frota.application.dto.CodeSnippetDTO;
import com.example.frota.domain.entity.CodeSnippet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CodeSnippetMapper {

    @Mapping(source = "wcagRule.id", target = "wcagRuleId")
    @Mapping(source = "wcagRule.title", target = "wcagRuleTitle")
    @Mapping(source = "wcagRule.criterionNumber", target = "wcagRuleCriterion")
    CodeSnippetDTO toDTO(CodeSnippet entity);

    @Mapping(target = "wcagRule", ignore = true)
    CodeSnippet toEntity(CodeSnippetDTO dto);
}
