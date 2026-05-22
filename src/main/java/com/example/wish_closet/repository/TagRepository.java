package com.example.wish_closet.repository;

import com.example.wish_closet.entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TagRepository extends JpaRepository<Tag, Long> {
}