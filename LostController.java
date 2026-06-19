package com.retriva.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.retriva.project.entity.Lost;
import com.retriva.project.repository.LostRepository;

@Controller
public class LostController {

    @Autowired
    private LostRepository repo;

    @PostMapping("/report-lost")
    public String saveLostItem(
            @ModelAttribute Lost item) {

        item.setStatus("Pending");

        repo.save(item);

        return "redirect:/lostlist";
    }
}