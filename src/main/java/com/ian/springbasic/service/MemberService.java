package com.ian.springbasic.service;

import com.ian.springbasic.domain.Member;
import com.ian.springbasic.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

//@Service
public class MemberService {

    private final MemberRepository memberRepository;

    //    @Autowired
    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    /**
     * 회원가입
     * 동일한 이름이 이미 존재하는 경우 가입 불가능 (name = 유니크)
     */
    public Long join(Member member) {
        // 동일한 이름이 이미 존재하는 경우 예외 발생
        validateDuplicateName(member);
        memberRepository.save(member);

        return member.getId();
    }

    /**
     * 전체 회원 목록 조회
     */
    public List<Member> findAll() {
        return memberRepository.findAll();
    }

    /**
     * 단일 회원 조회
     */
    public Optional<Member> findById(Long id) {
        return memberRepository.findById(id);
    }

    private void validateDuplicateName(Member member) {
        memberRepository.findByName(member.getName())
                .ifPresent(m -> {
                    throw new IllegalArgumentException("이미 존재하는 회원입니다.");
                });
    }
}
