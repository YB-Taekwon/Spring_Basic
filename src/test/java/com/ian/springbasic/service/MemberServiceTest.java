package com.ian.springbasic.service;

import com.ian.springbasic.domain.Member;
import com.ian.springbasic.repository.MemoryMemberRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MemberServiceTest {

    MemberService memberService;
    MemoryMemberRepository memberRepository;

    // 의존 관계 주입 (DI)
    @BeforeEach
    void beforeEach() {
        memberRepository = new MemoryMemberRepository();
        memberService = new MemberService(memberRepository);
    }

    @AfterEach
    void afterEach() {
        memberRepository.clear();
    }

    @Test
    void join() {
        // given
        Member member = new Member();
        member.setName("name");

        // when
        memberService.join(member);

        // then
        Member result = memberService.findById(member.getId()).get();
        assertThat(member.getName()).isEqualTo(result.getName());
    }

    @Test
    void duplicate_name_error() {
        // given
        Member member1 = new Member();
        member1.setName("name");

        Member member2 = new Member();
        member2.setName("name");

        // when
//        memberService.join(member1);
//        try {
//            memberService.join(member2);
//        } catch (IllegalArgumentException e) {
//            // then
//            assertThat(e.getMessage()).isEqualTo("이미 존재하는 회원입니다.");
//        }

        memberService.join(member1);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> memberService.join(member2));

        // then
        assertThat(e.getMessage()).isEqualTo("이미 존재하는 회원입니다.");
    }
}