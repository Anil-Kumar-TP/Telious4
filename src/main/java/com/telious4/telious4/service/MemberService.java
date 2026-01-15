package com.telious4.telious4.service;

import com.telious4.telious4.entities.Member;

import java.util.List;

public interface MemberService {

    List<Member> getAllMembers();

    Member getMemberById(Long id);
}
