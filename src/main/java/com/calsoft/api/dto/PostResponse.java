package com.calsoft.api.dto;

import com.calsoft.api.entity.Post;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PostResponse {

    private Long id;
    private String postBy;
    private LocalDateTime postDt;
    private String postDetails;

    public PostResponse(Post post) {
        this.id = post.getId();
        this.postBy = post.getPostBy();
        this.postDt = post.getPostDt();
        this.postDetails = post.getPostDetails();
    }
}
