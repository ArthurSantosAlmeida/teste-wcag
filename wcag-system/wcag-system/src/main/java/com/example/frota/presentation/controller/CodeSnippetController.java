package com.example.frota.presentation.controller;

import com.example.frota.application.dto.CodeSnippetDTO;
import com.example.frota.application.service.CodeSnippetService;
import com.example.frota.application.service.WcagRuleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/snippets")
@RequiredArgsConstructor
public class CodeSnippetController {

    private final CodeSnippetService service;
    private final WcagRuleService wcagRuleService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("snippets", service.findAll());
        return "snippet/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("snippet", new CodeSnippetDTO());
        model.addAttribute("wcagRules", wcagRuleService.findAll());
        model.addAttribute("languages", getLanguages());
        return "snippet/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("snippet") CodeSnippetDTO dto,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("wcagRules", wcagRuleService.findAll());
            model.addAttribute("languages", getLanguages());
            return "snippet/form";
        }
        service.save(dto);
        redirectAttributes.addFlashAttribute("successMessage", "Trecho de código criado com sucesso!");
        return "redirect:/snippets";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("snippet", service.findById(id));
        model.addAttribute("wcagRules", wcagRuleService.findAll());
        model.addAttribute("languages", getLanguages());
        return "snippet/form";
    }

    @PostMapping("/{id}/update")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("snippet") CodeSnippetDTO dto,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("wcagRules", wcagRuleService.findAll());
            model.addAttribute("languages", getLanguages());
            return "snippet/form";
        }
        service.update(id, dto);
        redirectAttributes.addFlashAttribute("successMessage", "Trecho de código atualizado com sucesso!");
        return "redirect:/snippets";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        service.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Trecho de código removido com sucesso!");
        return "redirect:/snippets";
    }

    private String[] getLanguages() {
        return new String[]{"HTML", "CSS", "JavaScript", "Java", "TypeScript", "Python", "SQL", "XML", "JSON", "Outro"};
    }
}
