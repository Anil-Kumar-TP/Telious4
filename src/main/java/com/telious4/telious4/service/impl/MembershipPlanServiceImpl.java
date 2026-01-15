package com.telious4.telious4.service.impl;

import com.telious4.telious4.entities.MembershipPlan;
import com.telious4.telious4.repositories.MembershipPlanRepository;
import com.telious4.telious4.service.MembershipPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MembershipPlanServiceImpl implements MembershipPlanService {

    private final MembershipPlanRepository membershipPlanRepository;


    @Override
    public List<MembershipPlan> getAllMembershipPlan() {
        return membershipPlanRepository.findAll();
    }

    @Override
    public MembershipPlan getMembershipPlanById(Long id) {
        return membershipPlanRepository.findById(id).orElse(null);
    }
}
