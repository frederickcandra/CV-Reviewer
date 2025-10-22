package com.rakamin.aievaluator.service;

import com.rakamin.aievaluator.model.Document;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;

@Service
public class AIService {
    @Value("${openai.api.key}")
    private String openaiApiKey;

    @Data
    public static class CVEvaluation {
        private double matchRate;
        private String feedback;
    }

    @Data
    public static class ProjectEvaluation {
        private double score;
        private String feedback;
    }

    @Retryable(
        value = {Exception.class},
        maxAttempts = 3,
        backoff = @Backoff(delay = 1000, multiplier = 2)
    )
    public CompletableFuture<CVEvaluation> evaluateCV(Document cv, String jobTitle) {
        return CompletableFuture.supplyAsync(() -> {
            // TODO: Implement actual OpenAI API call with proper prompting
            // 1. Extract text from CV PDF
            // 2. Get relevant sections from vector DB
            // 3. Generate evaluation using LLM
            CVEvaluation evaluation = new CVEvaluation();
            evaluation.setMatchRate(0.82); // Example value
            evaluation.setFeedback("Strong in backend and cloud, limited AI integration experience...");
            return evaluation;
        });
    }

    @Retryable(
        value = {Exception.class},
        maxAttempts = 3,
        backoff = @Backoff(delay = 1000, multiplier = 2)
    )
    public CompletableFuture<ProjectEvaluation> evaluateProject(Document projectReport) {
        return CompletableFuture.supplyAsync(() -> {
            // TODO: Implement actual OpenAI API call with proper prompting
            // 1. Extract text from project report PDF
            // 2. Get relevant sections from vector DB
            // 3. Generate evaluation using LLM
            ProjectEvaluation evaluation = new ProjectEvaluation();
            evaluation.setScore(4.5);
            evaluation.setFeedback("Meets prompt chaining requirements, lacks error handling robustness...");
            return evaluation;
        });
    }

    @Retryable(
        value = {Exception.class},
        maxAttempts = 3,
        backoff = @Backoff(delay = 1000, multiplier = 2)
    )
    public String generateOverallSummary(CVEvaluation cvEval, ProjectEvaluation projectEval) {
        // TODO: Implement actual OpenAI API call to generate overall summary
        return "Good candidate fit, would benefit from deeper RAG knowledge...";
    }
}
