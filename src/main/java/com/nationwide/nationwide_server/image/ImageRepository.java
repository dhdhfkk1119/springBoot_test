package com.nationwide.nationwide_server.image;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ImageRepository extends JpaRepository<Image,Long> {

    @Query("select i from Image i where i.community.id = :communityId")
    List<String> findByCommunityId(@Param("communityId") Long communityId);


    @Query("select i from Image i where i.community.id = :communityId")
    List<Image> findByCommunityListId(@Param("communityId") Long communityId);
}
