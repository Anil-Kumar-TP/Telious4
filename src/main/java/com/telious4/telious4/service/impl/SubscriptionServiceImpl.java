package com.telious4.telious4.service.impl;

import com.telious4.telious4.entities.Member;
import com.telious4.telious4.entities.MembershipPlan;
import com.telious4.telious4.entities.Subscription;
import com.telious4.telious4.repositories.MemberRepository;
import com.telious4.telious4.repositories.MembershipPlanRepository;
import com.telious4.telious4.repositories.SubscriptionRepository;
import com.telious4.telious4.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final MemberRepository memberRepository;
    private final MembershipPlanRepository membershipPlanRepository;

    @Override
    public void createSubscription(Long memberId, Long planId, LocalDate startDate) {
        Member member = memberRepository.findById(memberId).orElseThrow(()->new IllegalArgumentException("Member not found"));

        MembershipPlan membershipPlan = membershipPlanRepository.findById(planId).orElseThrow(()->new IllegalArgumentException("Plan not found"));

        LocalDate calculatedEndDate = startDate.plusDays(membershipPlan.getDurationDays());

        Subscription subscription = new Subscription();
        subscription.setMember(member);
        subscription.setMembershipPlan(membershipPlan);
        subscription.setStartDate(startDate);
        subscription.setEndDate(calculatedEndDate);
        subscription.setActive(true);

        subscriptionRepository.save(subscription);
    }
}
