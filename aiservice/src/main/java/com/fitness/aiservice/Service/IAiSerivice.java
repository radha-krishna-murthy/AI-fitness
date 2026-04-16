package com.fitness.aiservice.Service;

import com.fitness.aiservice.models.Recommendation;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IAiSerivice {
    ResponseEntity<List<Recommendation>> getUserRecommendations(String userId);

   Recommendation getActivityRecommendations(String activityId);
}
