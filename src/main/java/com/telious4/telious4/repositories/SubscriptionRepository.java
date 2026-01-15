package com.telious4.telious4.repositories;

import com.telious4.telious4.dtos.SubscriptionDto;
import com.telious4.telious4.entities.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription,Long> {

    @Query("""
            SELECT new com.telious4.telious4.dtos.SubscriptionDto(s.id,s.member.name,s.membershipPlan.planName,s.startDate,s.endDate,s.isActive)
            FROM Subscription s
            """)
    List<SubscriptionDto> fetchReport();
}
