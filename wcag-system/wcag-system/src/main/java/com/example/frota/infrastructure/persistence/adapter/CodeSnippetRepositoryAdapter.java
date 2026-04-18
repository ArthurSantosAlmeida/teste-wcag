package com.example.frota.infrastructure.persistence.adapter;

import com.example.frota.domain.entity.CodeSnippet;
import com.example.frota.domain.repository.CodeSnippetRepository;
import com.example.frota.infrastructure.persistence.jpa.CodeSnippetJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CodeSnippetRepositoryAdapter implements CodeSnippetRepository {

    private final CodeSnippetJpaRepository jpaRepository;

    @Override
    public List<CodeSnippet> findAll() {
        return jpaRepository.findAllWithWcagRule();
    }

    @Override
    public Optional<CodeSnippet> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public CodeSnippet save(CodeSnippet snippet) {
        return jpaRepository.save(snippet);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }
}
