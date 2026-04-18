package com.example.frota.presentation.controller;

import com.example.frota.application.dto.WcagRuleDTO;
import com.example.frota.application.service.WcagRuleService;
import com.example.frota.domain.enums.WcagLevel;
import com.example.frota.domain.enums.WcagPrinciple;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/wcag")
@RequiredArgsConstructor
public class WcagRuleController {

    private final WcagRuleService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("rules", service.findAll());
        return "wcag/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("rule", new WcagRuleDTO());
        addFormEnums(model);
        return "wcag/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("rule") WcagRuleDTO dto,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            addFormEnums(model);
            return "wcag/form";
        }
        service.save(dto);
        redirectAttributes.addFlashAttribute("successMessage", "Regra WCAG criada com sucesso!");
        return "redirect:/wcag";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("rule", service.findById(id));
        addFormEnums(model);
        return "wcag/form";
    }

    @PostMapping("/{id}/update")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("rule") WcagRuleDTO dto,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            addFormEnums(model);
            return "wcag/form";
        }
        service.update(id, dto);
        redirectAttributes.addFlashAttribute("successMessage", "Regra WCAG atualizada com sucesso!");
        return "redirect:/wcag";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        service.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Regra WCAG removida com sucesso!");
        return "redirect:/wcag";
    }

    private void addFormEnums(Model model) {
        model.addAttribute("levels", WcagLevel.values());
        model.addAttribute("principles", WcagPrinciple.values());
    }
}
