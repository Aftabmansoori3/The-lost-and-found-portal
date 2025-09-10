package com.example.lostfound.controller;

import com.example.lostfound.model.Item;
import com.example.lostfound.model.User;
import com.example.lostfound.repo.ItemRepository;
import com.example.lostfound.repo.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class ItemController {

    private final ItemRepository itemRepo;
    private final UserRepository userRepo;

    public ItemController(ItemRepository itemRepo, UserRepository userRepo) {
        this.itemRepo = itemRepo;
        this.userRepo = userRepo;
    }

    @GetMapping("/home")
    public String home(Model model) {
        List<Item> lost = itemRepo.findByCategoryOrderByPostedAtDesc("LOST");
        List<Item> found = itemRepo.findByCategoryOrderByPostedAtDesc("FOUND");
        model.addAttribute("lostList", lost);
        model.addAttribute("foundList", found);
        return "index";
    }

    @GetMapping("/post")
    public String postForm(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if(user==null) return "redirect:/login";
        model.addAttribute("item", new Item());
        return "post";
    }

    @PostMapping("/post")
    public String submitPost(Item item, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if(user==null) return "redirect:/login";
        item.setUser(user);
        item.setPostedAt(LocalDateTime.now());
        itemRepo.save(item);
        return "redirect:/home";
    }

    @GetMapping("/item/{id}")
    public String viewItem(@PathVariable Long id, Model model) {
        var opt = itemRepo.findById(id);
        if(opt.isEmpty()) return "redirect:/home";
        model.addAttribute("item", opt.get());
        return "view";
    }

    @GetMapping("/search")
    public String search(@RequestParam(required=false) String q, Model model) {
        List<Item> results = q==null || q.isBlank() ? List.of() : itemRepo.findByTitleContainingIgnoreCase(q);
        model.addAttribute("results", results);
        model.addAttribute("query", q);
        return "search";
    }
}
