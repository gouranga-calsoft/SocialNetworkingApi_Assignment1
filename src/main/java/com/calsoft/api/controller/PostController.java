package com.calsoft.api.controller;

import com.calsoft.api.dto.PostResponse;
import com.calsoft.api.service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    /**
     * GET /getPostsUploaded
     *
     * Returns paginated posts instead of the entire dataset.
     * This eliminates the DB timeout by fetching data in small chunks.
     *
     * Query Params:
     *   page   - Page number, 0-indexed (default: 0)
     *   size   - Number of records per page (default: 20)
     *   sortBy - Column to sort by (default: postDt)
     *
     * Examples:
     *   GET /getPostsUploaded                         → first 20 records
     *   GET /getPostsUploaded?page=1&size=10          → records 11-20
     *   GET /getPostsUploaded?page=0&size=5&sortBy=postBy
     */
    @GetMapping("/getPostsUploaded")
    public Page<PostResponse> getPostsUploaded(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "postDt") String sortBy
    ) {
        return postService.getPostsUploaded(page, size, sortBy);
    }

    /**
     * GET /getPostsByUser?postBy=alice&page=0&size=10
     *
     * Returns paginated posts filtered by a specific user.
     */
    @GetMapping("/getPostsByUser")
    public Page<PostResponse> getPostsByUser(
            @RequestParam String postBy,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return postService.getPostsByUser(postBy, page, size);
    }
}
