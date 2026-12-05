package com.vtu.cyberawareness.repository;

import com.vtu.cyberawareness.model.QuizQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuizQuestionRepository extends JpaRepository<QuizQuestion, Long> {
    List<QuizQuestion> findByActiveTrueOrderByDisplayOrderAsc();
}
