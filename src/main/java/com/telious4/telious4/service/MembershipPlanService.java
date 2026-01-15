package com.telious4.telious4.service;

import com.telious4.telious4.entities.MembershipPlan;

import java.util.List;

public interface MembershipPlanService {

    List<MembershipPlan> getAllMembershipPlan();

    MembershipPlan getMembershipPlanById(Long id);
}
