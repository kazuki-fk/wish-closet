package com.example.wish_closet.controller;

import com.example.wish_closet.entity.Tag;
import com.example.wish_closet.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/tags")
public class TagController {

  private final TagRepository tagRepository;

  @GetMapping
  public String index(Model model) {
    model.addAttribute("tags", tagRepository.findAll());
    return "tags/index";
  }

  @PostMapping
  public String create(@RequestParam String name) {
    Tag tag = Tag.builder()
        .name(name)
        .build();
    tagRepository.save(tag);
    return "redirect:/tags";
  }

  @PostMapping("/{id}/delete")
  public String delete(@PathVariable Long id) {
    tagRepository.deleteById(id);
    return "redirect:/tags";
  }
}