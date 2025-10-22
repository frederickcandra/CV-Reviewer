package com.rakamin.aievaluator.service;

import com.rakamin.aievaluator.model.Document;
import com.rakamin.aievaluator.model.EvaluationJob;
import com.rakamin.aievaluator.repository.EvaluationJobRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;

@Service
public class EvaluationService {
    private final EvaluationJobRepository evaluationJobRepository;
    private final AIService aiService;
    private final DocumentService documentService;

    public EvaluationService(
            EvaluationJobRepository evaluationJobRepository,
            AIService aiService,
            DocumentService documentService) {
        this.evaluationJobRepository = evaluationJobRepository;
        this.aiService = aiService;
        this.documentService = documentService;
    }

    public EvaluationJob createEvaluation(String jobTitle, Long cvId, Long projectReportId) {
        Document cv = documentService.getDocument(cvId);
        Document projectReport = documentService.getDocument(projectReportId);

        EvaluationJob job = new EvaluationJob();
        job.setJobTitle(jobTitle);
        job.setCv(cv);
        job.setProjectReport(projectReport);

        EvaluationJob savedJob = evaluationJobRepository.save(job);
        startEvaluation(savedJob);
        return savedJob;
    }

    @Async
    protected void startEvaluation(EvaluationJob job) {
        try {
            job.setStatus(EvaluationJob.JobStatus.PROCESSING);
            evaluationJobRepository.save(job);

            // Perform CV evaluation
            CompletableFuture<AIService.CVEvaluation> cvEvaluation =
                aiService.evaluateCV(job.getCv(), job.getJobTitle());

            // Perform project evaluation
            CompletableFuture<AIService.ProjectEvaluation> projectEvaluation =
                aiService.evaluateProject(job.getProjectReport());

            // Wait for both evaluations to complete
            AIService.CVEvaluation cvResult = cvEvaluation.get();
            AIService.ProjectEvaluation projectResult = projectEvaluation.get();

            // Generate final summary
            String overallSummary = aiService.generateOverallSummary(cvResult, projectResult);

            // Update job with results
            job.setCvMatchRate(cvResult.getMatchRate());
            job.setCvFeedback(cvResult.getFeedback());
            job.setProjectScore(projectResult.getScore());
            job.setProjectFeedback(projectResult.getFeedback());
            job.setOverallSummary(overallSummary);
            job.setStatus(EvaluationJob.JobStatus.COMPLETED);

        } catch (Exception e) {
            job.setStatus(EvaluationJob.JobStatus.FAILED);
            // Log the error
        } finally {
            evaluationJobRepository.save(job);
        }
    }

    public EvaluationJob getEvaluation(Long id) {
        return evaluationJobRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Evaluation job not found"));
    }
}
