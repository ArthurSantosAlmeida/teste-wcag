package com.example.frota.application.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CodeSnippetDTO {

    private Long id;

    @NotBlank(message = "Título é obrigatório")
    private String title;

    private String description;

    @NotBlank(message = "Linguagem é obrigatória")
    private String language;

    @NotBlank(message = "Código é obrigatório")
    private String code;

    private Long wcagRuleId;
    private String wcagRuleTitle;
    private String wcagRuleCriterion;
}
