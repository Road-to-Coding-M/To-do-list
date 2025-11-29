package com.example.todo.controller;

import com.example.todo.dto.TodoDTO;
import com.example.todo.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequestMapping("/")
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    @GetMapping
    public String index(Model model, @ModelAttribute("todo") TodoDTO todo) {
        model.addAttribute("todos", service.findAll());
        return "index";
    }

    @PostMapping("/add")
    public String add(@Valid @ModelAttribute("todo") TodoDTO dto,
                      BindingResult result,
                      Model model) {
        if (result.hasErrors()) {
            model.addAttribute("todos", service.findAll());
            return "index";
        }
        service.saveFromDto(dto);
        return "redirect:/";
    }

    @PostMapping("/{id}/toggle")
    public String toggle(@PathVariable Long id) {
        service.toggleCompleted(id);
        return "redirect:/";
    }


    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            boolean ok = service.delete(id);
            if (!ok) ra.addFlashAttribute("msg", "Item not found");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Delete failed: " + e.getClass().getSimpleName());
        }
        return "redirect:/";
}
}
