package com.ian.springbasic.repository;

import com.ian.springbasic.domain.Member;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class JdbcTemplateMemberRepository implements MemberRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcTemplateMemberRepository(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public Member save(Member member) {
        // SimpleJdbcInsert: insert sql을 직접 작성하지 않아도 테이블명 및 컬럼명만 설정하면 내부에서 insert 쿼리를 대신 작성 및 실행
        SimpleJdbcInsert insert = new SimpleJdbcInsert(jdbcTemplate);
        insert.withTableName("member").usingGeneratedKeyColumns("id"); // 테이블 지정, DB가 자동으로 생성하는 ID 컬럼 지정

        // insert 할 컬럼의 데이터 설정
        Map<String, Object> params = new HashMap<>();
        params.put("name", member.getName()); // name 컬럼에 member.getName 설정

        // 실행 결과로 받은 실제 테이블 ID 반환 및 member에 세팅
        Number id = insert.executeAndReturnKey(new MapSqlParameterSource(params));
        member.setId(id.longValue());

        return member;
    }

    @Override
    public Optional<Member> findById(Long id) {
        List<Member> result = jdbcTemplate.query("select * from member where id = ?", memberRowMapper(), id);

        return result.stream().findAny();
    }

    @Override
    public Optional<Member> findByName(String name) {
        List<Member> result = jdbcTemplate.query("select * from member where name = ?", memberRowMapper(), name);

        return result.stream().findAny();
    }

    @Override
    public List<Member> findAll() {
        return jdbcTemplate.query("select * from member", memberRowMapper());
    }

    // RowMapper: ResultSet (rs)의 한 행(row)을 자바의 객체 1개로 변환해주는 매퍼
    private RowMapper<Member> memberRowMapper() {
        return (rs, rowNum) -> {
            Member member = new Member();

            // 현재 행의 id, name 값을 꺼내 member에 세팅
            member.setId(rs.getLong("id"));
            member.setName(rs.getString("name"));

            return member;
        };
    }
}
