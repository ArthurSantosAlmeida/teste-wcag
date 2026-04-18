package com.example.frota.application.dto;

import com.example.frota.domain.enums.WcagLevel;
import com.example.frota.domain.enums.WcagPrinciple;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WcagRuleDTO {

    private Long id;

    @NotBlank(message = "Número do critério é obrigatório")
    @Pattern(regexp = "\\d+\\.\\d+\\.\\d+", message = "Formato inválido. Use: X.X.X (ex: 1.1.1)")
    private String criterionNumber;

    @NotBlank(message = "Título é obrigatório")
    private String title;

    private String description;

    @NotNull(message = "Nível é obrigatório")
    private WcagLevel level;

    @NotNull(message = "Princípio é obrigatório")
    private WcagPrinciple principle;

    @NotBlank(message = "Diretriz é obrigatória")
    private String guideline;

    private String howToMeet;
}
