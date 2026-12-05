package com.vtu.cyberawareness.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vtu.cyberawareness.dto.AwarenessDto;
import com.vtu.cyberawareness.model.AwarenessContent;
import com.vtu.cyberawareness.repository.AwarenessContentRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class AwarenessService {

    private final AwarenessContentRepository repository;
    private final ObjectMapper objectMapper;

    public AwarenessService(AwarenessContentRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    public List<AwarenessDto> getAwarenessContent(String category) {
        List<AwarenessContent> entities = (category == null || category.isBlank() || "ALL".equalsIgnoreCase(category))
                ? repository.findAllByOrderByContentIdAsc()
                : repository.findByCategoryIgnoreCaseOrderByContentIdAsc(category.trim());

        return entities.stream().map(this::toDto).toList();
    }

    private AwarenessDto toDto(AwarenessContent entity) {
        return new AwarenessDto(
                entity.getContentId(),
                entity.getTitle(),
                entity.getCategory(),
                entity.getSummary(),
                entity.getBody(),
                parseStringList(entity.getRedFlagsJson()),
                parseStringList(entity.getPreventionStepsJson()),
                entity.getSourceUrl()
        );
    }

    private List<String> parseStringList(String json) {
        try {
            return objectMapper.readValue(json, new TypeReference<>() {});
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }
}
