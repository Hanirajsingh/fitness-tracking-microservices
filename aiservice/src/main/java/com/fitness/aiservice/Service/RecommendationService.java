package com.fitness.aiservice.Service;

import com.fitness.aiservice.Repository.RecommendationRepository;
import com.fitness.aiservice.model.Recommendation;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
    @RequiredArgsConstructor
    public class RecommendationService {
        private final RecommendationRepository recommendatiionRepository;

        public  List<Recommendation> getUserRecommendation(String userId) {
          return recommendatiionRepository.findByUserId(userId);

        }

    public  Recommendation getActivityRecommendation(String activityId) {

            return recommendatiionRepository.findByActivityId(activityId)
                    .orElseThrow(() -> new RuntimeException("No recommendation found for this activity:" + activityId));
        }
}

