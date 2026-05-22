package com.example.wish_closet.service;

import com.example.wish_closet.entity.Category;
import com.example.wish_closet.entity.Item;
import com.example.wish_closet.entity.Tag;
import com.example.wish_closet.repository.CategoryRepository;
import com.example.wish_closet.repository.ItemRepository;
import com.example.wish_closet.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ItemService {

  private final ItemRepository itemRepository;
  private final CategoryRepository categoryRepository;
  private final TagRepository tagRepository;

  public List<Item> findAll() {
    return itemRepository.findAll();
  }

  public Item findById(Long id) {
    return itemRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("アイテムが見つかりません。id: " + id));
  }

  @Transactional
  public Item save(Item item) {
    return itemRepository.save(item);
  }

  @Transactional
  public void deleteById(Long id) {
    itemRepository.deleteById(id);
  }

  public List<Category> findAllCategories() {
    return categoryRepository.findAll();
  }

  public List<Tag> findAllTags() {
    return tagRepository.findAll();
  }

  public Set<Tag> findTagsByIds(List<Long> tagIds) {
    if (tagIds == null || tagIds.isEmpty()) {
      return new HashSet<>();
    }
    return new HashSet<>(tagRepository.findAllById(tagIds));
  }
}