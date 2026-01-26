package com.ian.springbasic.service;

import com.ian.springbasic.domain.Member;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest // 스프링 컨테이너와 테스트를 함께 실행
@Transactional // 테스트 코드에 붙으면 테스트 시작 전에 트랜잭션 실행, 완료 후에 항상 롤백 (DB 데이터가 남지 않아 다음 테스트에 영향을 주지 않음)
class MemberServiceIntegrationTest {

    @Autowired
    MemberService memberService;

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

        memberService.join(member1);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> memberService.join(member2));

        // then
        assertThat(e.getMessage()).isEqualTo("이미 존재하는 회원입니다.");
    }
}