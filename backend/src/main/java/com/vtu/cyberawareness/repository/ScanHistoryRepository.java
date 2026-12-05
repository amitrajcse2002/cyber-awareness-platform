package com.vtu.cyberawareness.repository;

import com.vtu.cyberawareness.model.ScanHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ScanHistoryRepository extends JpaRepository<ScanHistory, Long> {
    @Query("SELECT s.inputType, s.riskLevel, COUNT(s) FROM ScanHistory s GROUP BY s.inputType, s.riskLevel")
    List<Object[]> countGroupedByTypeAndRisk();
}
