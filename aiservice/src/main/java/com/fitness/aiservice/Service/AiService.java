package com.fitness.aiservice.Service;
import com.fitness.aiservice.Repository.RecommendationRepository;
import com.fitness.aiservice.models.Recommendation;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;

//@AllArgsConstructor
//@RequiredArgsConstructor
@Service
public class AiService implements IAiSerivice {


    private final RecommendationRepository repository;

    public AiService(RecommendationRepository repository) {
        this.repository = repository;
    }


    @Override
    public ResponseEntity<List<Recommendation>> getUserRecommendations(String userId) {
        return repository.findByUserId(userId);
    }

    @Override
    public Recommendation getActivityRecommendations(String activityId) {
       return repository.findByActivityId(activityId)
               .orElseThrow(()->new RuntimeException("No activity found"));
    }
}
