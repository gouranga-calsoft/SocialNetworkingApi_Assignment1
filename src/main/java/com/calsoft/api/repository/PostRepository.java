package com.calsoft.api.repository;

import com.calsoft.api.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    // Spring Data JPA auto-generates paginated SQL: SELECT * FROM posts LIMIT ? OFFSET ?
    Page<Post> findAll(Pageable pageable);

    // Filter posts by a specific user with pagination
    Page<Post> findByPostBy(String postBy, Pageable pageable);
}
