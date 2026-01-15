package com.telious4.telious4.repositories;

import com.telious4.telious4.entities.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member,Long> {
}
