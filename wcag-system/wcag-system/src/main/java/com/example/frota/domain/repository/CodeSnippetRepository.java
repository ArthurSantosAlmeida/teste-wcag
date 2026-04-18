package com.example.frota.domain.repository;

import com.example.frota.domain.entity.CodeSnippet;

import java.util.List;
import java.util.Optional;

public interface CodeSnippetRepository {
    List<CodeSnippet> findAll();
    Optional<CodeSnippet> findById(Long id);
    CodeSnippet save(CodeSnippet snippet);
    void deleteById(Long id);
    boolean existsById(Long id);
}
