package com.flashframe.service;

import com.flashframe.dto.review.ReviewResponse;
import com.flashframe.exception.ResourceNotFoundException;
import com.flashframe.repository.ReviewRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public List<ReviewResponse> findAllApproved() {
        return reviewRepository.findAllByApprovedTrueOrderByCreatedAtDesc().stream()
                .map(review -> new ReviewResponse(
                        review.getId(),
                        review.getAuthorName(),
                        review.getRating(),
                        review.getText(),
                        review.getCreatedAt()
                ))
                .toList();
    }

    public void delete(Long id) {
        if (!reviewRepository.existsById(id)) {
            throw new ResourceNotFoundException("Review not found");
        }
        reviewRepository.deleteById(id);
    }
}
