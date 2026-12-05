package com.vtu.cyberawareness.repository;

import com.vtu.cyberawareness.model.AwarenessContent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AwarenessContentRepository extends JpaRepository<AwarenessContent, Long> {
    List<AwarenessContent> findByCategoryIgnoreCaseOrderByContentIdAsc(String category);
    List<AwarenessContent> findAllByOrderByContentIdAsc();
}
