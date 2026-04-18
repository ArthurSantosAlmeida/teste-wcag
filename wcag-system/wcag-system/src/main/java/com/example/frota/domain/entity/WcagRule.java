package com.example.frota.domain.entity;

import com.example.frota.domain.enums.WcagLevel;
import com.example.frota.domain.enums.WcagPrinciple;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "wcag_rules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WcagRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "criterion_number", nullable = false, length = 10, unique = true)
    private String criterionNumber;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 5)
    private WcagLevel level;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private WcagPrinciple principle;

    @Column(nullable = false)
    private String guideline;

    @Column(name = "how_to_meet", columnDefinition = "TEXT")
    private String howToMeet;
}
