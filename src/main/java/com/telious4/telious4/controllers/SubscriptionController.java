package com.telious4.telious4.controllers;

import com.telious4.telious4.service.MemberService;
import com.telious4.telious4.service.MembershipPlanService;
import com.telious4.telious4.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;
    private final MemberService memberService;
    private final MembershipPlanService membershipPlanService;


    @GetMapping("/subscribe")
    public String loadSubscribePage(
            @RequestParam(required = false) Long memberId,
            @RequestParam(required = false) Long planId,
            Model model
    ) {

        model.addAttribute("members", memberService.getAllMembers());
        model.addAttribute("plans", membershipPlanService.getAllMembershipPlan());

        if (memberId != null) {
            model.addAttribute("selectedMember",
                               memberService.getMemberById(memberId));
        }

        if (planId != null) {
            model.addAttribute("selectedPlan",
                               membershipPlanService.getMembershipPlanById(planId));
        }

        return "subscription";
    }

    @PostMapping("/subscribe")
    public String subscribe(
            @RequestParam Long memberId,
            @RequestParam Long planId,
           @RequestParam LocalDate startDate
    ) {
        subscriptionService.createSubscription(memberId, planId, startDate);
        return "redirect:/report";
    }

}
