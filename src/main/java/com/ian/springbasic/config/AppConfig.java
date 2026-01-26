package com.ian.springbasic.config;

import com.ian.springbasic.aop.TimeTraceAop;
import com.ian.springbasic.repository.MemberRepository;
import com.ian.springbasic.service.MemberService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    /**
     * Spring Data JPA의 경우, JpaRepository를 상속받으면 스프링에서 자동으로 빈을 등록해주기 때문에
     * class 구현체와 달리 수동으로 빈을 등록하지 않아도 의존성을 주입받아 사용할 수 있다.
     * (빈 등록 메서드 (@Bean) 생략 가능)
     */
    private final MemberRepository memberRepository;

    public AppConfig(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

//    private final DataSource dataSource;
//    private final EntityManager em;

//    @Autowired
//    public AppConfig(DataSource dataSource, EntityManager em) {
//        this.dataSource = dataSource;
//        this.em = em;
//    }

//    @Bean
//    public MemberRepository memberRepository() {
//        return new MemoryMemberRepository();
//        return new JdbcMemberRepository(dataSource);
//        return new JdbcTemplateMemberRepository(dataSource);
//        return new JpaMemberRepository(em);
//    }

    @Bean
    public MemberService memberService() {
        return new MemberService(memberRepository);
    }
}
