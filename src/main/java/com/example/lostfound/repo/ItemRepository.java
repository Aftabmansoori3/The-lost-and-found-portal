package com.example.lostfound.repo;

import com.example.lostfound.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByCategoryOrderByPostedAtDesc(String category);
    List<Item> findByTitleContainingIgnoreCase(String title);
}
