package com.example.provider.controller;

import com.example.provider.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private DataService dataService;

    @GetMapping("/status")
    public String getStatus(Model model) {
        model.addAttribute("enabled", dataService.isEnabled());
        model.addAttribute("currentValue", dataService.getCurrentValue());
        return "index";
    }

    @PostMapping("/toggle")
    public String toggleService() {
        dataService.toggleService();
        return "redirect:/admin/status";
    }
}
