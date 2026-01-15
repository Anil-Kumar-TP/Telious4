package com.telious4.telious4.service;

import java.time.LocalDate;

public interface SubscriptionService {

    void createSubscription(Long memberId, Long planId, LocalDate startDate);
}
