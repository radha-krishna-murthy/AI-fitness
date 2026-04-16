package com.fitness.activityService.service;

import com.fitness.activityService.Mapper.ActivityResponseMapper;
import com.fitness.activityService.dto.ActivityRequest;
import com.fitness.activityService.dto.ActivityResponse;
import com.fitness.activityService.model.Activity;
import com.fitness.activityService.repo.ActivityRepo;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

import javax.management.RuntimeErrorException;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ActivityService implements IActivityService {

    private final ActivityRepo activityRepo;
    private final ActivityResponseMapper activityResponseMapper;
    private final UserValidationService userValidationService;
    private final RabbitTemplate rabbitTemplate;
    @Value("${rabbitmq.exchange.name}")
    String exhcange;
    @Value("${rabbitmq.routing.key}")
    String routingKey;

    @Override
    public ActivityResponse trackActivity(ActivityRequest request) {
        boolean isValidUser=userValidationService.validateUser(request.getUserId());
        if(!isValidUser){
            throw new  RuntimeException("Invalid User: "+request.getUserId());
        }
        Activity activity = Activity.builder()
                .userId(request.getUserId())
                .type(request.getType())
                .duration(request.getDuration())
                .caloriesBurned(request.getCaloriesBurned())
                .startTime(request.getStartTime())
                .additionalMetrics(request.getAdditionalMetrics())
                .build();

        Activity savedActivity = activityRepo.save(activity);
        //publish to ai service for recommendations
        try{
            rabbitTemplate.convertAndSend(exhcange,routingKey,savedActivity);
        }catch(Exception e){
            log.error("Failes to publish activity to rabbitMQ");
        }
        return activityResponseMapper.activityToActivityResponse(savedActivity);
    }

    @Override
    public List<ActivityResponse> getUserActivities(String userId) {
        List<Activity> activities = activityRepo.findByUserId(userId);
        return activities.stream()
                .map(activityResponseMapper::activityToActivityResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ActivityResponse getActivities(String activityId) {
        return activityRepo.findById(activityId)
                .map(activityResponseMapper::activityToActivityResponse)
                .orElseThrow(()->new RuntimeException("no activity found for id"+activityId));
    }
}