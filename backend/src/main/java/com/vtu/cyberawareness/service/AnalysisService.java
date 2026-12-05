package com.vtu.cyberawareness.service;

import com.vtu.cyberawareness.dto.AnalysisResponse;
import com.vtu.cyberawareness.dto.MatchedIndicator;
import com.vtu.cyberawareness.model.ScanHistory;
import com.vtu.cyberawareness.repository.ScanHistoryRepository;
import com.vtu.cyberawareness.rule.MessageRuleEngine;
import com.vtu.cyberawareness.rule.RiskLevel;
import com.vtu.cyberawareness.rule.UrlRuleEngine;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class AnalysisService {

    private static final String DISCLAIMER =
            "Educational indicator only: this rule-based checker does not visit links, scan devices, or prove that a URL or message is safe or malicious.";

    private final UrlRuleEngine urlRuleEngine;
    private final MessageRuleEngine messageRuleEngine;
    private final ScanHistoryRepository scanHistoryRepository;

    public AnalysisService(
            UrlRuleEngine urlRuleEngine,
            MessageRuleEngine messageRuleEngine,
            ScanHistoryRepository scanHistoryRepository
    ) {
        this.urlRuleEngine = urlRuleEngine;
        this.messageRuleEngine = messageRuleEngine;
        this.scanHistoryRepository = scanHistoryRepository;
    }

    @Transactional
    public AnalysisResponse analyzeUrl(String url) {
        UrlRuleEngine.UrlEvaluation evaluation = urlRuleEngine.evaluate(url);
        return buildAndPersistMetadata("URL", evaluation.cappedScore(), evaluation.indicators());
    }

    @Transactional
    public AnalysisResponse analyzeMessage(String message) {
        MessageRuleEngine.MessageEvaluation evaluation = messageRuleEngine.evaluate(message);
        return buildAndPersistMetadata("MESSAGE", evaluation.cappedScore(), evaluation.indicators());
    }

    private AnalysisResponse buildAndPersistMetadata(
            String inputType,
            int score,
            List<MatchedIndicator> indicators
    ) {
        RiskLevel riskLevel = RiskLevel.fromScore(score);

        // Privacy rule: persist only aggregate scan metadata, never raw user input
        ScanHistory history = new ScanHistory();
        history.setInputType(inputType);
        history.setScore(score);
        history.setRiskLevel(riskLevel.name());
        history.setMatchedRuleCount(indicators.size());
        scanHistoryRepository.save(history);

        List<String> advice = buildSafetyAdvice(inputType, riskLevel, indicators);
        return new AnalysisResponse(
                inputType,
                score,
                riskLevel.name(),
                riskLevel.getLabel(),
                riskLevel.getInterpretation(),
                indicators,
                advice,
                DISCLAIMER
        );
    }

    private List<String> buildSafetyAdvice(String inputType, RiskLevel level, List<MatchedIndicator> indicators) {
        List<String> advice = new ArrayList<>();
        if ("URL".equals(inputType)) {
            advice.add("Do not enter passwords, OTPs, PINs, or bank card details unless you navigated manually to the official domain.");
            advice.add("Compare the domain carefully against the official organisation website.");
        } else {
            advice.add("Never share OTPs, UPI PINs, or passwords over SMS, WhatsApp, or phone calls.");
        }

        boolean hasDigitalArrest = indicators.stream().anyMatch(i -> "DIGITAL_ARREST".equals(i.category()));
        boolean hasMaliciousApp = indicators.stream().anyMatch(i -> "MALICIOUS_APPS".equals(i.category()));

        if (hasDigitalArrest) {
            advice.add("Indian agencies (Police, CBI, TRAI, NCB, Customs) never conduct 'digital arrests' or demand verification transfers over video calls. Disconnect immediately.");
        }
        if (hasMaliciousApp) {
            advice.add("Do not install .apk files received in chats and never install AnyDesk/TeamViewer for strangers claiming to process refunds or KYC.");
        }
        if (level != RiskLevel.LOW) {
            advice.add("If money was lost or an extortion attempt occurred, call National Cyber Crime Helpline 1930 or report at cybercrime.gov.in immediately.");
        } else {
            advice.add("Even with a low indicator score, always verify unexpected requests through an official phone number or app.");
        }
        return advice;
    }
}
