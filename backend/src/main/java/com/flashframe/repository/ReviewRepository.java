package com.flashframe.repository;

import com.flashframe.entity.Review;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findAllByApprovedTrueOrderByCreatedAtDesc();
}
