package com.vtu.cyberawareness.repository;

import com.vtu.cyberawareness.model.SurveyQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SurveyQuestionRepository extends JpaRepository<SurveyQuestion, Long> {
    List<SurveyQuestion> findByActiveTrueOrderByDisplayOrderAsc();
}
