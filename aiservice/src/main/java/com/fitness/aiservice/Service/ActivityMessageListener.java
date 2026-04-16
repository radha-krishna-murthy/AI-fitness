package com.fitness.aiservice.Service;

import com.fitness.aiservice.Repository.RecommendationRepository;
import com.fitness.aiservice.models.Activity;
import com.fitness.aiservice.models.Recommendation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
//@RequiredArgsConstructor

public class ActivityMessageListener {

    private final ActivityAIService aiService;
    private final RecommendationRepository recommendationRepository;

    public ActivityMessageListener(ActivityAIService aiService, RecommendationRepository recommendationRepository) {
        this.aiService = aiService;
        this.recommendationRepository = recommendationRepository;
    }

    @RabbitListener(queues = "activity.queue")
    public void processActivity(Activity activity){
        log.info("Received Activity for processing:{} ",activity.getId());
        Recommendation recommendation = aiService.generateRecommendation(activity);
        recommendationRepository.save(recommendation);
    }
}
