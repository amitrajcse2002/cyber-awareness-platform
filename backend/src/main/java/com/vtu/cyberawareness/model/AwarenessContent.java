package com.vtu.cyberawareness.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "awareness_content")
public class AwarenessContent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "content_id")
    private Long contentId;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(nullable = false, length = 500)
    private String summary;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String body;

    @Column(name = "red_flags_json", nullable = false, columnDefinition = "TEXT")
    private String redFlagsJson;

    @Column(name = "prevention_steps_json", nullable = false, columnDefinition = "TEXT")
    private String preventionStepsJson;

    @Column(name = "source_url", length = 500)
    private String sourceUrl;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

    public Long getContentId() { return contentId; }
    public void setContentId(Long contentId) { this.contentId = contentId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }
    public String getRedFlagsJson() { return redFlagsJson; }
    public void setRedFlagsJson(String redFlagsJson) { this.redFlagsJson = redFlagsJson; }
    public String getPreventionStepsJson() { return preventionStepsJson; }
    public void setPreventionStepsJson(String preventionStepsJson) { this.preventionStepsJson = preventionStepsJson; }
    public String getSourceUrl() { return sourceUrl; }
    public void setSourceUrl(String sourceUrl) { this.sourceUrl = sourceUrl; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
