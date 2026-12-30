package com.fitness.activityservice.Service;

import com.fitness.activityservice.Repository.ActivityRepository;
import com.fitness.activityservice.dto.ActivityRequest;
import com.fitness.activityservice.dto.ActivityResponse;
import com.fitness.activityservice.model.Activity;

import lombok.RequiredArgsConstructor;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService {
    private final ActivityRepository activityRepository;
    private final UserValidationService userValidationService;

    public  ActivityResponse trackActivity(ActivityRequest request) {

        System.out.println("1. validating user....");
        boolean isvalidUser = userValidationService.validateUser(request.getUserId());

        System.out.println("1. validating user...." +isvalidUser);

        if (!isvalidUser){
            throw new RuntimeException("Invalid User:" + request.getUserId());
        }
        System.out.println("3. Creating activity...");

        Activity activity = Activity.builder()
                .userId(request.getUserId())
                .type(request.getType())
                .duration(request.getDuration())
                .caloriesBurned(request.getCaloriesBurned())
                .startTime(request.getStartTime())
                .additionalMetrics(request.getAdditionalMetrics())
                .build();

        System.out.println("4. saving activity to mongodb...");
        Activity savedActivity = activityRepository.save(activity);
        System.out.println("5. Activity saved successfully!....");
        return maptoResponse(savedActivity);
    }

    private ActivityResponse maptoResponse(Activity activity){
        ActivityResponse response =new ActivityResponse();
        response.setId(activity.getId());
        response.setUserId(activity.getUserId());
        response.setType(activity.getType());
        response.setDuration(activity.getDuration());
        response.setCaloriesBurned(activity.getCaloriesBurned());
        response.setStartTime(activity.getStartTime());
        response.setAdditionalMetrics(activity.getAdditionalMetrics());
        response.setUpdatedAt(activity.getUpdatedAt());

        return response;
    }

    public  List<ActivityResponse> getUserActivities(String userId) {
        List <Activity> activities = activityRepository.findByUserId(userId);
        return activities.stream()
                .map(this:: maptoResponse)
                .collect(Collectors.toList());
    }

    public  ActivityResponse getActivityById(String activityId) {

        return activityRepository.findById(activityId)
                .map( this:: maptoResponse)
                .orElseThrow( () -> new RuntimeException("Activity not found with id: " + activityId));
    }
}
