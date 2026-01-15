package com.ian.springbasic.config;

import com.ian.springbasic.repository.MemberRepository;
import com.ian.springbasic.repository.MemoryMemberRepository;
import com.ian.springbasic.service.MemberService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public MemberRepository memberRepository() {
        return new MemoryMemberRepository();
    }

    @Bean
    public MemberService memberService() {
        return new MemberService(memberRepository());
    }
}
