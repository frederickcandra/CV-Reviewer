package com.rakamin.aievaluator.controller;

import com.rakamin.aievaluator.model.Document;
import com.rakamin.aievaluator.model.EvaluationJob;
import com.rakamin.aievaluator.service.DocumentService;
import com.rakamin.aievaluator.service.EvaluationService;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

@RestController
@RequestMapping("/api")
public class EvaluationController {
    private final DocumentService documentService;
    private final EvaluationService evaluationService;

    public EvaluationController(DocumentService documentService, EvaluationService evaluationService) {
        this.documentService = documentService;
        this.evaluationService = evaluationService;
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadDocument(
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") String type) throws IOException {
        Document.DocumentType docType = Document.DocumentType.valueOf(type.toUpperCase());
        Document document = documentService.saveDocument(file, docType);
        return ResponseEntity.ok(document);
    }

    @Data
    static class EvaluationRequest {
        private String jobTitle;
        private Long cvId;
        private Long projectReportId;
    }

    @PostMapping("/evaluate")
    public ResponseEntity<?> startEvaluation(@RequestBody EvaluationRequest request) {
        EvaluationJob job = evaluationService.createEvaluation(
            request.getJobTitle(),
            request.getCvId(),
            request.getProjectReportId()
        );
        return ResponseEntity.ok(job);
    }

    @GetMapping("/result/{id}")
    public ResponseEntity<?> getResult(@PathVariable Long id) {
        EvaluationJob job = evaluationService.getEvaluation(id);
        return ResponseEntity.ok(job);
    }
}
