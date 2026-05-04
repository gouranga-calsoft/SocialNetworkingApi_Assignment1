package com.calsoft.api.service;

import com.calsoft.api.dto.PostResponse;
import com.calsoft.api.repository.PostRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    /**
     * Fetches all posts with pagination and sorting.
     * This prevents the DB timeout by returning only a small chunk of data at a time.
     *
     * @param page    Page number (0-indexed)
     * @param size    Number of records per page
     * @param sortBy  Column name to sort by (e.g. "postDt", "postBy")
     * @return        A Page object containing records + metadata (totalElements, totalPages, etc.)
     */
    public Page<PostResponse> getPostsUploaded(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return postRepository.findAll(pageable)
                .map(PostResponse::new);
    }

    /**
     * Fetches posts filtered by a specific user with pagination.
     */
    public Page<PostResponse> getPostsByUser(String postBy, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("postDt").descending());
        return postRepository.findByPostBy(postBy, pageable)
                .map(PostResponse::new);
    }
}
