package com.example.campus.repository;

import com.example.campus.domain.Member;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class MemberRepository {
    private final Map<Long, Member> members = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Member> findAll() {
        return new ArrayList<>(members.values());
    }

    public Optional<Member> findById(Long id) {
        return Optional.ofNullable(members.get(id));
    }

    public Member save(Member member) {
        if (member.getId() == null) {
            member.setId(idGenerator.getAndIncrement());
        }
        members.put(member.getId(), member);
        return member;
    }

    public void deleteById(Long id) {
        members.remove(id);
    }

    public boolean existsById(Long id) {
        return members.containsKey(id);
    }
}

