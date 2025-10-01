package com.nationwide.nationwide_server.member;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member,Long> {

    @Query("select m from Member m where m.id = :userId")
    Optional<Member> findByUserId(@Param("userId") Long userId);

    @Query("select m from Member m where m.username = :userName")
    Optional<Member> findByUserName(@Param("userName") String userName); // 아이디 비교

    @Query("select m from Member m where m.password = :password")
    Optional<Member> findByUserPassword(@Param("password") String password); // 비밀번호 비교
}
