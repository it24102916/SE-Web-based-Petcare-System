package com.example.petcaresystem.dto;

import com.example.petcaresystem.model.Feedback;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackDTO {

    private Long id;
    private Feedback.FeedbackType feedbackType;
    private Integer rating;
    private Feedback.FeedbackCategory category;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long ownerId;
    private String ownerName;

    // Static constructor from Entity
    public static FeedbackDTO fromEntity(Feedback feedback) {
        return FeedbackDTO.builder()
                .id(feedback.getId())
                .feedbackType(feedback.getFeedbackType())
                .rating(feedback.getRating())
                .category(feedback.getCategory())
                .description(feedback.getDescription())
                .createdAt(feedback.getCreatedAt())
                .updatedAt(feedback.getUpdatedAt())
                .ownerId(feedback.getOwner().getId())
                .ownerName(feedback.getOwnerName())
                .build();
    }
}