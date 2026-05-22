package com.example.wish_closet.controller;

import com.example.wish_closet.entity.Category;
import com.example.wish_closet.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/categories")
public class CategoryController {

  private final CategoryRepository categoryRepository;

  @GetMapping
  public String index(Model model) {
    model.addAttribute("categories", categoryRepository.findAll());
    return "categories/index";
  }

  @PostMapping
  public String create(@RequestParam String name) {
    Category category = Category.builder()
        .name(name)
        .build();
    categoryRepository.save(category);
    return "redirect:/categories";
  }

  @PostMapping("/{id}/delete")
  public String delete(@PathVariable Long id) {
    categoryRepository.deleteById(id);
    return "redirect:/categories";
  }
}