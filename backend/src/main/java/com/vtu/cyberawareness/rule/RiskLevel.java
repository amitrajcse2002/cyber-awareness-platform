package com.vtu.cyberawareness.rule;

public enum RiskLevel {
    LOW("Low indicator score",
            "Few configured warning patterns detected; this is not proof of safety."),
    MEDIUM("Medium indicator score",
            "Some warning patterns detected; verify independently through an official website or helpline."),
    HIGH("High indicator score",
            "Multiple or serious warning patterns detected; do not click links, install apps, or transfer funds.");

    private final String label;
    private final String interpretation;

    RiskLevel(String label, String interpretation) {
        this.label = label;
        this.interpretation = interpretation;
    }

    public String getLabel() {
        return label;
    }

    public String getInterpretation() {
        return interpretation;
    }

    public static RiskLevel fromScore(int score) {
        if (score >= 50) {
            return HIGH;
        }
        if (score >= 20) {
            return MEDIUM;
        }
        return LOW;
    }
}
