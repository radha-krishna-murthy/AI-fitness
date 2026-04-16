package com.fitness.activityService.Mapper;
import com.fitness.activityService.dto.ActivityResponse;
import com.fitness.activityService.model.Activity;
import org.springframework.stereotype.Component;

@Component
public class ActivityResponseMapper {
    public ActivityResponse activityToActivityResponse(Activity activity){
        ActivityResponse activityResponse=ActivityResponse.builder()
                .id(activity.getId())
                .userId(activity.getUserId())
                .caloriesBurned(activity.getCaloriesBurned())
                .duration(activity.getDuration())
                .type(activity.getType())
                .additionalMetrics(activity.getAdditionalMetrics())
                .startTime(activity.getStartTime())
                .build();
        return activityResponse;
    }
}
