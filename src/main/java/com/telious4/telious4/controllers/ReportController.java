package com.telious4.telious4.controllers;

import com.telious4.telious4.repositories.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class ReportController {

    private final SubscriptionRepository subscriptionRepository;

    @GetMapping("/report")
    public String showReport(Model model) {
        model.addAttribute("reportList", subscriptionRepository.fetchReport());
        return "report";
    }
}