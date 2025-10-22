package com.rakamin.aievaluator.repository;

import com.rakamin.aievaluator.model.EvaluationJob;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EvaluationJobRepository extends JpaRepository<EvaluationJob, Long> {
}
