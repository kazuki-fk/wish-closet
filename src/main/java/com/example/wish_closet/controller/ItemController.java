package com.example.wish_closet.controller;

import com.example.wish_closet.entity.Item;
import com.example.wish_closet.enums.Priority;
import com.example.wish_closet.enums.Status;
import com.example.wish_closet.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Controller
@RequiredArgsConstructor
@RequestMapping("/items")
public class ItemController {

  private final ItemService itemService;
  private static final String UPLOAD_DIR = "uploads/";

  @GetMapping
  public String index(Model model) {
    model.addAttribute("items", itemService.findAll());
    return "items/index";
  }

  @GetMapping("/{id}")
  public String show(@PathVariable Long id, Model model) {
    model.addAttribute("item", itemService.findById(id));
    return "items/show";
  }

  @GetMapping("/new")
  public String newForm(Model model) {
    model.addAttribute("categories", itemService.findAllCategories());
    model.addAttribute("tags", itemService.findAllTags());
    model.addAttribute("priorities", Priority.values());
    model.addAttribute("statuses", Status.values());
    return "items/form";
  }

  @PostMapping
  public String create(
      @RequestParam String name,
      @RequestParam(required = false) String brand,
      @RequestParam(required = false) Integer price,
      @RequestParam(required = false) String url,
      @RequestParam(required = false) String memo,
      @RequestParam Priority priority,
      @RequestParam Status status,
      @RequestParam(required = false) Long categoryId,
      @RequestParam(required = false) List<Long> tagIds,
      @RequestParam(required = false) MultipartFile imageFile) throws IOException {

    String imagePath = saveImageFile(imageFile);

    Item item = Item.builder()
        .name(name)
        .brand(brand)
        .price(price)
        .url(url)
        .memo(memo)
        .imagePath(imagePath)
        .priority(priority)
        .status(status)
        .category(categoryId != null ? itemService.findAllCategories()
            .stream()
            .filter(c -> c.getId().equals(categoryId))
            .findFirst()
            .orElse(null) : null)
        .tags(itemService.findTagsByIds(tagIds))
        .build();

    itemService.save(item);
    return "redirect:/items";
  }

  @GetMapping("/{id}/edit")
  public String editForm(@PathVariable Long id, Model model) {
    model.addAttribute("item", itemService.findById(id));
    model.addAttribute("categories", itemService.findAllCategories());
    model.addAttribute("tags", itemService.findAllTags());
    model.addAttribute("priorities", Priority.values());
    model.addAttribute("statuses", Status.values());
    return "items/form";
  }

  @PostMapping("/{id}/update")
  public String update(
      @PathVariable Long id,
      @RequestParam String name,
      @RequestParam(required = false) String brand,
      @RequestParam(required = false) Integer price,
      @RequestParam(required = false) String url,
      @RequestParam(required = false) String memo,
      @RequestParam Priority priority,
      @RequestParam Status status,
      @RequestParam(required = false) Long categoryId,
      @RequestParam(required = false) List<Long> tagIds,
      @RequestParam(required = false) MultipartFile imageFile) throws IOException {

    Item existing = itemService.findById(id);
    String imagePath = imageFile != null && !imageFile.isEmpty()
        ? saveImageFile(imageFile)
        : existing.getImagePath();

    Item updated = Item.builder()
        .id(existing.getId())
        .name(name)
        .brand(brand)
        .price(price)
        .url(url)
        .memo(memo)
        .imagePath(imagePath)
        .priority(priority)
        .status(status)
        .category(categoryId != null ? itemService.findAllCategories()
            .stream()
            .filter(c -> c.getId().equals(categoryId))
            .findFirst()
            .orElse(null) : null)
        .tags(itemService.findTagsByIds(tagIds))
        .createdAt(existing.getCreatedAt())
        .build();

    itemService.save(updated);
    return "redirect:/items";
  }

  @PostMapping("/{id}/delete")
  public String delete(@PathVariable Long id) {
    itemService.deleteById(id);
    return "redirect:/items";
  }

  private String saveImageFile(MultipartFile imageFile) throws IOException {
    if (imageFile == null || imageFile.isEmpty()) {
      return null;
    }
    String fileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();
    Path uploadPath = Paths.get(UPLOAD_DIR);
    if (!Files.exists(uploadPath)) {
      Files.createDirectories(uploadPath);
    }
    Files.copy(imageFile.getInputStream(), uploadPath.resolve(fileName));
    return fileName;
  }
}