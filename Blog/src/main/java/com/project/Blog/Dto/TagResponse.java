package com.project.Blog.Dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TagResponse {
    private UUID id;
    private String name;
    private Integer postCount;
}
