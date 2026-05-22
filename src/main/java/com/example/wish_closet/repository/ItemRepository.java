package com.example.wish_closet.repository;

import com.example.wish_closet.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}