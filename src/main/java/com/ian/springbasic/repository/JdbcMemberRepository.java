package com.ian.springbasic.repository;

import com.ian.springbasic.domain.Member;
import org.springframework.jdbc.datasource.DataSourceUtils;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcMemberRepository implements MemberRepository {

    // 1. 스프링에서 데이터소스를 받아옴
    private final DataSource dataSource;

    public JdbcMemberRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Member save(Member member) {
        // 2. DB 쿼리 작성
        String sql = "insert into member(name) values(?)";

        Connection conn = null; // DB 연결 객체 (세션)
        PreparedStatement ps = null; // SQL 실행 객체
        ResultSet rs = null; // SELECT 결과

        try {
            // 3. 데이터소스에서 DB 연결을 획득
            conn = getConnection();

            // 4. ps 생성 (insert 쿼리 실행)
            ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // DB에 전송할 insert 쿼리, 테이블 ID 값 설정
            ps.setString(1, member.getName()); // 1번째 인덱스(sql에서 첫 번째 ?)에 member.getName 설정
            ps.executeUpdate(); // DB에 쿼리 전송 (insert 실행)

            // 5. rs로 실행 결과를 받아옴
            rs = ps.getGeneratedKeys(); // Statement.RETURN_GENERATED_KEYS로 설정한 ID 값을 받아옴

            // rs 값이 존재하면 member에 세팅 (실제 테이블 ID 값 세팅)
            if (rs.next()) {
                member.setId(rs.getLong(1));
            } else {
                throw new SQLException("id 조회 실패");
            }

            return member;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, ps, rs);
        }
    }

    @Override
    public Optional<Member> findById(Long id) {
        String sql = "select * from member where id = ?";

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = getConnection();

            // ps 생성 (SQL select 쿼리 실행)
            ps = conn.prepareStatement(sql); // DB에 전송할 select 쿼리
            ps.setLong(1, id); // 1번째 인덱스(sql에서 첫 번째 ?)에 id 설정

            // 실행 결과
            rs = ps.executeQuery(); // select 쿼리를 실행한 결과를 rs로 받아옴

            // rs 값이 존재하면 member에 세팅
            if (rs.next()) {
                Member member = new Member();
                member.setId(rs.getLong("id"));
                member.setName(rs.getString("name"));

                return Optional.of(member);
            } else {
                return Optional.empty();
            }
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, ps, rs);
        }
    }

    @Override
    public List<Member> findAll() {
        String sql = "select * from member";

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            List<Member> members = new ArrayList<>();

            while (rs.next()) {
                Member member = new Member();
                member.setId(rs.getLong("id"));
                member.setName(rs.getString("name"));
                members.add(member);
            }

            return members;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, ps, rs);
        }
    }

    @Override
    public Optional<Member> findByName(String name) {
        String sql = "select * from member where name = ?";

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = getConnection();

            ps = conn.prepareStatement(sql);
            ps.setString(1, name);

            rs = ps.executeQuery();

            if (rs.next()) {
                Member member = new Member();
                member.setId(rs.getLong("id"));
                member.setName(rs.getString("name"));

                return Optional.of(member);
            }
            return Optional.empty();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, ps, rs);
        }
    }

    // Connection을 받아오거나 닫을 때는 DataSourceUtils를 사용
    private Connection getConnection() {
        return DataSourceUtils.getConnection(dataSource);
    }

    private void close(Connection conn, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if (ps != null) {
                ps.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if (conn != null) {
                close(conn);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void close(Connection conn) throws SQLException {
        DataSourceUtils.releaseConnection(conn, dataSource);
    }
}