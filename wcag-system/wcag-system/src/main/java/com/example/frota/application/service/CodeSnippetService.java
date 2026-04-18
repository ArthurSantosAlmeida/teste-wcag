package com.example.frota.application.service;

import com.example.frota.application.dto.CodeSnippetDTO;

import java.util.List;

public interface CodeSnippetService {
    List<CodeSnippetDTO> findAll();
    CodeSnippetDTO findById(Long id);
    CodeSnippetDTO save(CodeSnippetDTO dto);
    CodeSnippetDTO update(Long id, CodeSnippetDTO dto);
    void deleteById(Long id);
}
