package com.calsoft.api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "posts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "post_by", nullable = false)
    private String postBy;

    @Column(name = "post_dt")
    private LocalDateTime postDt;

    @Column(name = "post_details", length = 2000)
    private String postDetails;
}
