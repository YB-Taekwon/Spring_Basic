package com.ian.springbasic.repository;

import com.ian.springbasic.domain.Member;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class MemoryMemberRepositoryTest {

    MemoryMemberRepository repository = new MemoryMemberRepository();

    // 테스트 시 테스트 순서에 의존성을 가지면 안 되기 때문에 테스트 완료 후 테스트에 사용된 데이터를 제거
    @AfterEach
    void afterEach() {
        repository.clear();
    }

    @Test
    void save() {
        // given
        Member member = new Member();
        member.setName("name");

        // when
        repository.save(member);
        Member result = repository.findById(member.getId()).get();

        // then
        assertThat(member).isEqualTo(result);
    }

    @Test
    void findByName() {
        // given
        Member member1 = new Member();
        member1.setName("name1");
        repository.save(member1);

        Member member2 = new Member();
        member2.setName("name2");
        repository.save(member2);

        // when
        Member result = repository.findByName("name1").get();

        // then
        assertThat(result).isEqualTo(member1);
    }

    @Test
    void findAll() {
        // given
        Member member1 = new Member();
        member1.setName("name1");
        repository.save(member1);

        Member member2 = new Member();
        member2.setName("name2");
        repository.save(member2);

        // when
        List<Member> result = repository.findAll();

        // then
        assertThat(result).hasSize(2);
    }
}