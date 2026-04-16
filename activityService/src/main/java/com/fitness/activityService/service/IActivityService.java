package com.fitness.activityService.service;

import java.util.List;

import org.jspecify.annotations.Nullable;

import com.fitness.activityService.dto.ActivityRequest;
import com.fitness.activityService.dto.ActivityResponse;

public interface IActivityService {
    ActivityResponse trackActivity(ActivityRequest request);

    
    List<ActivityResponse> getUserActivities(String userId);


  
    ActivityResponse getActivities(String activityId);
}
