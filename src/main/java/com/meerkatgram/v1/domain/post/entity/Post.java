package com.meerkatgram.v1.domain.post.entity;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class Post {
    private Long id;
    private Long user_id;
    private String content;
    private String image;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;
}

// 예제
// {
//     "id": 1,
//     "author": {
//     }
//     "userId": 2,
//     "nickname": 1
//     }