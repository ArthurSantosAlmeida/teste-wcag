package com.example.frota.infrastructure.mapper;

import com.example.frota.application.dto.CodeSnippetDTO;
import com.example.frota.domain.entity.CodeSnippet;
import com.example.frota.domain.entity.WcagRule;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-17T23:40:45-0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class CodeSnippetMapperImpl implements CodeSnippetMapper {

    @Override
    public CodeSnippetDTO toDTO(CodeSnippet entity) {
        if ( entity == null ) {
            return null;
        }

        CodeSnippetDTO.CodeSnippetDTOBuilder codeSnippetDTO = CodeSnippetDTO.builder();

        codeSnippetDTO.wcagRuleId( entityWcagRuleId( entity ) );
        codeSnippetDTO.wcagRuleTitle( entityWcagRuleTitle( entity ) );
        codeSnippetDTO.wcagRuleCriterion( entityWcagRuleCriterionNumber( entity ) );
        codeSnippetDTO.code( entity.getCode() );
        codeSnippetDTO.description( entity.getDescription() );
        codeSnippetDTO.id( entity.getId() );
        codeSnippetDTO.language( entity.getLanguage() );
        codeSnippetDTO.title( entity.getTitle() );

        return codeSnippetDTO.build();
    }

    @Override
    public CodeSnippet toEntity(CodeSnippetDTO dto) {
        if ( dto == null ) {
            return null;
        }

        CodeSnippet.CodeSnippetBuilder codeSnippet = CodeSnippet.builder();

        codeSnippet.code( dto.getCode() );
        codeSnippet.description( dto.getDescription() );
        codeSnippet.id( dto.getId() );
        codeSnippet.language( dto.getLanguage() );
        codeSnippet.title( dto.getTitle() );

        return codeSnippet.build();
    }

    private Long entityWcagRuleId(CodeSnippet codeSnippet) {
        if ( codeSnippet == null ) {
            return null;
        }
        WcagRule wcagRule = codeSnippet.getWcagRule();
        if ( wcagRule == null ) {
            return null;
        }
        Long id = wcagRule.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityWcagRuleTitle(CodeSnippet codeSnippet) {
        if ( codeSnippet == null ) {
            return null;
        }
        WcagRule wcagRule = codeSnippet.getWcagRule();
        if ( wcagRule == null ) {
            return null;
        }
        String title = wcagRule.getTitle();
        if ( title == null ) {
            return null;
        }
        return title;
    }

    private String entityWcagRuleCriterionNumber(CodeSnippet codeSnippet) {
        if ( codeSnippet == null ) {
            return null;
        }
        WcagRule wcagRule = codeSnippet.getWcagRule();
        if ( wcagRule == null ) {
            return null;
        }
        String criterionNumber = wcagRule.getCriterionNumber();
        if ( criterionNumber == null ) {
            return null;
        }
        return criterionNumber;
    }
}
