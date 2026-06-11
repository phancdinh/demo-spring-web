package org.example.demoweb.model;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryResponse {

    private Long id;
    private String name;
    private String description;
    private int productCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

