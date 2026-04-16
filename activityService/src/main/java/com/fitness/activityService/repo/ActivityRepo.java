package com.fitness.activityService.repo;

import com.fitness.activityService.model.Activity;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface ActivityRepo extends MongoRepository<Activity,String> {
    List<Activity> findByUserId(String userId);
}
