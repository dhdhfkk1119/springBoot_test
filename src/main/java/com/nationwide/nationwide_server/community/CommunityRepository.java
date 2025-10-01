package com.nationwide.nationwide_server.community;

import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommunityRepository extends JpaRepository<Community,Long> {

}
