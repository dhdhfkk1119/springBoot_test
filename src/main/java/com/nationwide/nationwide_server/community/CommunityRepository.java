package com.nationwide.nationwide_server.community;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface CommunityRepository extends JpaRepository<Community,Long> {

    @Query("select c from Community c " +
            "where (:keyword is null or c.title LIKE %:keyword% OR c.content LIKE %:keyword%)")
    Page<Community> findByKeyword(@Param("keyword") String keyword, Pageable pageable);
}
