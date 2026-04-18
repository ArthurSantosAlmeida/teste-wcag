package com.example.frota.infrastructure.persistence.jpa;

import com.example.frota.domain.entity.CodeSnippet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CodeSnippetJpaRepository extends JpaRepository<CodeSnippet, Long> {

    @Query("SELECT cs FROM CodeSnippet cs LEFT JOIN FETCH cs.wcagRule")
    List<CodeSnippet> findAllWithWcagRule();
}
