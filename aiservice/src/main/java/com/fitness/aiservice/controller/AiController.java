package com.fitness.aiservice.controller;
import com.fitness.aiservice.Service.IAiSerivice;
import com.fitness.aiservice.models.Recommendation;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//@AllArgsConstructor
//@RequiredArgsConstructor
//@NoArgsConstructor
@RestController
@RequestMapping("/api/recommendations")
public class AiController {
    private final IAiSerivice aiService;

    public AiController(IAiSerivice aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Recommendation>> getUserRecommendations(@PathVariable String userId){
        return aiService.getUserRecommendations(userId);
    }
    @GetMapping("/activity/{activityId}")
    public Recommendation getActivityRecommendations(@PathVariable String activityId){
        return aiService.getActivityRecommendations(activityId);
    }
}
